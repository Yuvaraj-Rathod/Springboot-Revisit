package in.yuvaraj.springbootrevision.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import in.yuvaraj.springbootrevision.dto.CreateTaskRequest;
import in.yuvaraj.springbootrevision.dto.TaskResponse;
import in.yuvaraj.springbootrevision.dto.UpdateTaskRequest;
import in.yuvaraj.springbootrevision.entity.Task;
import in.yuvaraj.springbootrevision.exception.TaskNotFoundException;
import in.yuvaraj.springbootrevision.mapper.TaskMapper;
import in.yuvaraj.springbootrevision.repository.TaskRepository;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private TaskMapper taskMapper;

    @InjectMocks
    private TaskService taskService;

    @Test
    public void shouldReturnAllTasks() {

        // Arrange
        Task task = new Task("testing 1", "testing", "PENDING");
        Task task2 = new Task("testing 2", "testing", "COMPLETED");

        when(taskRepository.findAll()).thenReturn(List.of(task, task2));

        // Act
        List<Task> result = taskService.getAllTasks();

        // Assert
        assertEquals(2, result.size());
        assertEquals("testing 1", result.get(0).getTitle());
        assertEquals("testing 2", result.get(1).getTitle());

        verify(taskRepository).findAll();
    }

    @Test
    public void shouldReturnTaskWhenIdExists() {

        // Arrange
        Task task = new Task("testing 3", "Testing find by id", "PENDING");

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        // Act
        Task result = taskService.getTaskById(1L);

        // Assert
        assertSame(task, result);
        verify(taskRepository).findById(1L);
    }

    @Test
    public void shouldThrowExceptionWhenTaskNotFound() {

        // Arrange
        Long id = 999L;

        when(taskRepository.findById(id)).thenReturn(Optional.empty());

        // Act + Assert
        TaskNotFoundException exception = assertThrows(
                TaskNotFoundException.class,
                () -> taskService.getTaskById(id)
        );

        assertEquals("Task not found with id: 999", exception.getMessage());
        verify(taskRepository).findById(id);
    }

    @Test
    public void shouldCreateTaskSuccessfully(){
        //ARRANGE
        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Learn Mockito");
        request.setDescription("Write unit tests");
        request.setStatus("PENDING");

        Task task = new Task("Learn Mockito","Write unit tests","PENDING"); // to check mapper ny sending dto
        Task savedTask = new Task("Learn Mockito", "Write unit tests", "PENDING");  //to return from save method
        TaskResponse response = new TaskResponse(1L, "Learn Mockito", "Write unit tests", "PENDING");  //return in dto

        when(taskMapper.toEntity(request)).thenReturn(task);
        when(taskRepository.save(task)).thenReturn(savedTask);
        when(taskMapper.toResponse(savedTask)).thenReturn(response);

        //ACT
        TaskResponse result = taskService.createTask(request);

        //ASSERT
        assertEquals(1L, result.getId());
        assertEquals("Learn Mockito", result.getTitle());
        assertEquals(request.getDescription(), result.getDescription());
        assertEquals(request.getStatus(), result.getStatus());
        assertEquals(request.getTitle(), result.getTitle());

        verify(taskMapper).toEntity(request);
        verify(taskRepository).save(task);
        verify(taskMapper).toResponse(savedTask);
    }

    @Test
    public void shoudlThrowErrorWhileUpdateIfIdDoNotExists(){

        when(taskRepository.findById(999L)).thenReturn(Optional.empty());

        TaskNotFoundException exception = assertThrows(TaskNotFoundException.class, () -> taskService.updateTask(999L, null));

        //ACT
        assertEquals("Task not found with id: 999", exception.getMessage());
        verify(taskRepository).findById(999L);

    }


    @Test
    public void shouldUpdateTaskSuccessfully() {

    // ARRANGE
         Long id = 1L;

         Task existingTask = new Task("Old title", "Old description", "PENDING");

         UpdateTaskRequest request = new UpdateTaskRequest();
         request.setTitle("Updated title");
         request.setDescription("Updated description");
         request.setStatus("COMPLETED");

         when(taskRepository.findById(id)).thenReturn(Optional.of(existingTask));
         when(taskMapper.toResponse(existingTask)).thenReturn(
            new TaskResponse(id, "Updated title", "Updated description", "COMPLETED")
         );

        // ACT
        TaskResponse result = taskService.updateTask(id, request);

        // ASSERT
        assertEquals("Updated title", result.getTitle());
        assertEquals("Updated description", result.getDescription());
        assertEquals("COMPLETED", result.getStatus());

        verify(taskRepository).findById(id);
        verify(taskMapper).toUpdate(request, existingTask);
        verify(taskMapper).toResponse(existingTask);
    }

    @Test
    public void shouldDeleteTaskSuccessfully() {
        Long id = 1L;
        Task task = new Task("Learn Mockito", "Testing delete", "PENDING");

        when(taskRepository.findById(id)).thenReturn(Optional.of(task));

        taskService.deleteTask(id);

        verify(taskRepository).findById(id);
        verify(taskRepository).delete(task);
    }

    @Test
    public void shouldThrowErrorWhileDeletingTask(){

        when(taskRepository.findById(1L)).thenReturn(Optional.empty());

        TaskNotFoundException ex = assertThrows(TaskNotFoundException.class, () -> taskService.deleteTask(1L));

        assertEquals("Task not found with id : 1", ex.getMessage());

        verify(taskRepository).findById(1L);

    }


}
