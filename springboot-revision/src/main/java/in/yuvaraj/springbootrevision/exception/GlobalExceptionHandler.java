package in.yuvaraj.springbootrevision.exception;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import in.yuvaraj.springbootrevision.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<ErrorResponse> taskNotFoundExceptionHandler(TaskNotFoundException ex){

        List<String> errorMessages = new ArrayList<>();
        errorMessages.add(ex.getMessage());
        ErrorResponse errorResponse = new ErrorResponse(
                                            LocalDateTime.now(),
                                            HttpStatus.NOT_FOUND.value(),
                                            HttpStatus.NOT_FOUND.getReasonPhrase(),
                                            errorMessages
                                        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> getBeanValidationError(MethodArgumentNotValidException ex){

         List<String> errorMessages = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(error -> error.getDefaultMessage())
            .toList();

        ErrorResponse errorResponse = new ErrorResponse(
            LocalDateTime.now(),
            400,
            "Bad Request",
            errorMessages
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> getJsonMalfunctionError(HttpMessageNotReadableException ex){
        List<String> errorMessages = new ArrayList<>();
        errorMessages.add("Invalid request body");
        ErrorResponse response = new ErrorResponse(LocalDateTime.now(), 400, "JSON Structure is malfunctioned", errorMessages);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
