package in.yuvaraj.springbootrevision.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import in.yuvaraj.springbootrevision.dto.CreateTaskRequest;
import in.yuvaraj.springbootrevision.dto.TaskResponse;
import in.yuvaraj.springbootrevision.dto.UpdateTaskRequest;
import in.yuvaraj.springbootrevision.entity.Task;
import in.yuvaraj.springbootrevision.exception.TaskNotFoundException;
import in.yuvaraj.springbootrevision.repository.TaskRepository;
import jakarta.transaction.Transactional;

@SpringBootTest
@Transactional     //This will make sure to drop records after successfully testing them
class TaskServiceIntegrationTest {

    @Autowired
    private TaskService taskService;

    @Autowired
    private TaskRepository taskRepository;

    @Test
    void shouldCreateTaskAndPersist(){

        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Test1");
        request.setDescription("Testing created task persistance");
        request.setStatus("COMPLETED");

        TaskResponse response = taskService.createTask(request);

        assertNotNull(response.getId());
        assertTrue(
                taskRepository.findById(response.getId()).isPresent()
            );

                             //or Else this method
        // Task savedTask = taskRepository.findById(response.getId()).orElseThrow();
        // assertEquals(response.getId(), savedTask.getId());
    }

    @Test
    void shouldPersistCorrectTaskDetails() {

        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Integration Test 2");
        request.setDescription("Verify persisted task details");
        request.setStatus("COMPLETED");

        TaskResponse response = taskService.createTask(request);

        Task savedTask = taskRepository.findById(response.getId())
                                       .orElseThrow();

        assertEquals(request.getTitle(), savedTask.getTitle());
        assertEquals(request.getDescription(), savedTask.getDescription());
        assertEquals(request.getStatus(), savedTask.getStatus());
    }

    @Test
    void shouldRetrieveTaskFromDatabase() {

        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Read Integration Test");
        request.setDescription("Testing retrieval from database");
        request.setStatus("PENDING");

        TaskResponse response = taskService.createTask(request);

        Task result = taskService.getTaskById(response.getId());

        assertNotNull(result);
        assertEquals(response.getId(), result.getId());
        assertEquals(request.getTitle(), result.getTitle());
    }

    @Test
    void shouldUpdateTaskInDatabase() {

        CreateTaskRequest createRequest = new CreateTaskRequest();
        createRequest.setTitle("Original Title");
        createRequest.setDescription("Original Description");
        createRequest.setStatus("PENDING");

        TaskResponse createdTask = taskService.createTask(createRequest);

        UpdateTaskRequest updateRequest = new UpdateTaskRequest();
        updateRequest.setTitle("Updated Title");
        updateRequest.setDescription("Updated Description");
        updateRequest.setStatus("COMPLETED");

        taskService.updateTask(createdTask.getId(), updateRequest);

        Task updatedTask = taskRepository.findById(createdTask.getId())
                                        .orElseThrow();

        assertEquals("Updated Title", updatedTask.getTitle());
        assertEquals("Updated Description", updatedTask.getDescription());
        assertEquals("COMPLETED", updatedTask.getStatus());
    }

    @Test
    void shouldDeleteTaskFromDatabase() {

        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Task to Delete");
        request.setDescription("Testing delete integration");
        request.setStatus("PENDING");

        TaskResponse response = taskService.createTask(request);

        taskService.deleteTask(response.getId());

        assertFalse(
                taskRepository.findById(response.getId()).isPresent()
        );
    }

    @Test
    void shouldThrowExceptionWhenTaskDoesNotExist(){
        assertThrows(TaskNotFoundException.class,
            () -> taskService.getTaskById(999L)
        );
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentTask() {

        assertThrows(
            TaskNotFoundException.class,
            () -> taskService.deleteTask(999L)
        );
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistentTask() {

        UpdateTaskRequest request = new UpdateTaskRequest();
        request.setTitle("Updated Title");
        request.setDescription("Updated Description");
        request.setStatus("COMPLETED");

        TaskNotFoundException exception = assertThrows(
                TaskNotFoundException.class,
                () -> taskService.updateTask(999L, request)
        );

        assertEquals(
                "Task not found with id: 999",
                exception.getMessage()
        );
    }

}
