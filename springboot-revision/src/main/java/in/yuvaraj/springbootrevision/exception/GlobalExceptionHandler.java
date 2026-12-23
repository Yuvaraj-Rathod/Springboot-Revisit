package in.yuvaraj.springbootrevision.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import in.yuvaraj.springbootrevision.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<ErrorResponse> taskNotFoundExceptionHandler(TaskNotFoundException ex){

        ErrorResponse errorResponse = new ErrorResponse(
                                            LocalDateTime.now(),
                                            HttpStatus.NOT_FOUND.value(),
                                            HttpStatus.NOT_FOUND.getReasonPhrase(), 
                                            ex.getMessage()
                                        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }
}
