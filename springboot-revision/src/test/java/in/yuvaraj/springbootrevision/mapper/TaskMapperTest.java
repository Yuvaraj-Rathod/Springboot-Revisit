package in.yuvaraj.springbootrevision.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import in.yuvaraj.springbootrevision.dto.CreateTaskRequest;
import in.yuvaraj.springbootrevision.dto.TaskResponse;
import in.yuvaraj.springbootrevision.dto.UpdateTaskRequest;
import in.yuvaraj.springbootrevision.entity.Task;

public class TaskMapperTest {

    private final TaskMapper taskMapper = new TaskMapper();

    @Test
    public void shouldConvertCreateRequestToEntity() {

    // ARRANGE
    CreateTaskRequest request = new CreateTaskRequest();
    request.setTitle("Learn Mockito");
    request.setDescription("Write mapper tests");
    request.setStatus("PENDING");

    // ACT
    Task result = taskMapper.toEntity(request);

    // ASSERT
    assertEquals("Learn Mockito", result.getTitle());
    assertEquals("Write mapper tests", result.getDescription());
    assertEquals("PENDING", result.getStatus());
    }

    @Test
    public void shouldConvertEntityToTaskResponse(){

        //ARRANGE
        Task task = new Task("test", "testing", "COMPLETED");

        //ACT
        TaskResponse response = taskMapper.toResponse(task);

        //ASSERT
        assertEquals("test", response.getTitle());
        assertEquals("testing", response.getDescription());
        assertEquals("COMPLETED", response.getStatus());
    }

    @Test
    public void shouldUpdateExistingTask() {

        // ARRANGE
        Task existingTask = new Task(
        "Old title", "Old description", "PENDING"
     );

         UpdateTaskRequest request = new UpdateTaskRequest();
         request.setTitle("New title");
         request.setDescription("New description");
         request.setStatus("COMPLETED");

         // ACT
         taskMapper.toUpdate(request, existingTask);

         // ASSERT
         assertEquals("New title", existingTask.getTitle());
         assertEquals("New description", existingTask.getDescription());
         assertEquals("COMPLETED", existingTask.getStatus());
    }
}
