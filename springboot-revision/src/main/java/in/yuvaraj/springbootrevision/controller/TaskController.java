package in.yuvaraj.springbootrevision.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.yuvaraj.springbootrevision.dto.CreateTaskRequest;
import in.yuvaraj.springbootrevision.dto.TaskResponse;
import in.yuvaraj.springbootrevision.dto.UpdateTaskRequest;
import in.yuvaraj.springbootrevision.entity.Task;
import in.yuvaraj.springbootrevision.service.TaskService;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getAllTasks(){
        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id){
        return taskService.getTaskById(id);
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody CreateTaskRequest createTaskRequest){
       return ResponseEntity.status(HttpStatus.CREATED).body(taskService.createTask(createTaskRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id, @Valid @RequestBody UpdateTaskRequest updateTaskRequest){
        TaskResponse updatedTaskResponse = taskService.updateTask(id, updateTaskRequest);
        return ResponseEntity.status(HttpStatus.OK).body(updatedTaskResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

}
