package in.yuvaraj.springbootrevision.controller;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import in.yuvaraj.springbootrevision.dto.CreateTaskRequest;
import in.yuvaraj.springbootrevision.dto.TaskResponse;
import in.yuvaraj.springbootrevision.dto.UpdateTaskRequest;
import in.yuvaraj.springbootrevision.entity.Task;
import in.yuvaraj.springbootrevision.exception.TaskNotFoundException;
import in.yuvaraj.springbootrevision.service.TaskService;


@WebMvcTest
public class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TaskService taskService;

    @Test
    void shouldReturnAllTasks() throws Exception{

        Task task1 = new Task("Learn Java", "Core Java", "PENDING");
        Task task2 = new Task("Learn Spring", "Spring Boot", "IN_PROGRESS");

        when(taskService.getAllTasks())
            .thenReturn(List.of(task1,task2));

        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].title").value("Learn Java"))
                .andExpect(jsonPath("$[1].title").value("Learn Spring"));
    }

    @Test
    void shouldGetTaskById() throws Exception {

        Task task1 = new Task("Learn Java", "Core Java", "PENDING");

        when(taskService.getTaskById(1L))
                .thenReturn(task1);

        mockMvc.perform(get("/api/tasks/1"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.title").value("Learn Java"))
               .andExpect(jsonPath("$.description").value("Core Java"))
               .andExpect(jsonPath("$.status").value("PENDING"));
    }

    @Test
    void shouldCreateTask() throws Exception{

        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Learn Spring Boot");
        request.setDescription("Learn MockMvc testing");
        request.setStatus("PENDING");

        TaskResponse response = new TaskResponse();
        response.setId(1L);
        response.setTitle("Learn Spring Boot");
        response.setDescription("Learn MockMvc testing");
        response.setStatus("PENDING");

        when(taskService.createTask(any(CreateTaskRequest.class)))
                .thenReturn(response);


        mockMvc.perform(post("/api/tasks")
               .contentType(MediaType.APPLICATION_JSON)
               .content("""
                    {
                        "title": "Learn Spring Boot",
                        "description": "Learn MockMvc testing",
                        "status": "PENDING"
                    }
                    """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Learn Spring Boot"))
                .andExpect(jsonPath("$.description").value("Learn MockMvc testing"))
                .andExpect(jsonPath("$.status").value("PENDING"));

    }

    @Test
    void shouldUpdateTask() throws Exception{

        TaskResponse response = new TaskResponse();
        response.setId(1L);
        response.setTitle("Learn Spring Boot");
        response.setDescription("Learn MockMvc testing");
        response.setStatus("PENDING");

        when(taskService.updateTask(eq(1L), any(UpdateTaskRequest.class)))
                .thenReturn(response);

        mockMvc.perform(put("/api/tasks/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                            "title" : "Learn Spring Boot",
                            "description" : "Learn MockMvc testing",
                            "status" : "PENDING"
                        }
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Learn Spring Boot"))
                .andExpect(jsonPath("$.description").value("Learn MockMvc testing"))
                .andExpect(jsonPath("$.status").value("PENDING"));
    }

    @Test
    void shouldDeleteTask() throws Exception{

        mockMvc.perform(delete("/api/tasks/1"))
               .andExpect(status().isNoContent());

        verify(taskService).deleteTask(1L);
    }

    //EXCEPTION HANDLING TEST CASES

    @Test
    void shouldReturn404WhenTaskDoesNotExist() throws Exception {

        when(taskService.getTaskById(999L))
                .thenThrow(new TaskNotFoundException("Task not found with id: 999"));

        mockMvc.perform(get("/api/tasks/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturn400WhenTitleIsMissing() throws Exception {

        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "description": "Learn MockMvc testing",
                        "status": "PENDING"
                    }
                    """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldNotCallServiceIfRequestVoilatesValidCases() throws Exception{

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "description": "Learn MockMvc testing",
                             "status": "PENDING"
                        }
                        """))
                    .andExpect(status().isBadRequest());

        verify(taskService, never()).createTask(any(CreateTaskRequest.class));
    }

    @Test
    void shouldNotCallServiceWhenStatusIsInvalid()throws Exception{

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "title" : "Learn Spring Boot",
                            "description" : "Learn MockMvc testing",
                            "status" : "INCOMPLETE"
                        }"""
                        ))
                    .andExpect(status().isBadRequest());

        verify(taskService, never())
                .createTask(any(CreateTaskRequest.class));
    }

    @Test
    void shouldNotCallServiceWhenUpdateTitleIsMissing() throws Exception {

         mockMvc.perform(put("/api/tasks/1")
                         .contentType(MediaType.APPLICATION_JSON)
                         .content("""
                        {
                           "description": "Learn MockMvc testing",
                           "status": "PENDING"
                        }
                    """))
                .andExpect(status().isBadRequest());

         verify(taskService, never())
                  .updateTask(eq(1L), any(UpdateTaskRequest.class));
    }

    @Test
    void shouldReturn404WhenUpdatingNonExistingTask() throws Exception {

            when(taskService.updateTask(eq(999L), any(UpdateTaskRequest.class)))
                 .thenThrow(new TaskNotFoundException("Task not found with id: 999"));

            mockMvc.perform(put("/api/tasks/999")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("""
                                {
                                    "title": "Learn Spring Boot",
                                    "description": "Learn MockMvc testing",
                                    "status": "PENDING"
                                }
                            """))
                 .andExpect(status().isNotFound());

            verify(taskService).updateTask(eq(999L), any(UpdateTaskRequest.class));
    }

    @Test
    void shouldReturn404WhenDeletingNonExistingTask() throws Exception {

            doThrow(new TaskNotFoundException("Task not found with id: 999"))
                    .when(taskService).deleteTask(999L);

            mockMvc.perform(delete("/api/tasks/999"))
                .andExpect(status().isNotFound());

            verify(taskService).deleteTask(999L);
    }

    @Test
    void shouldReturn400WhenUpdateRequestHasMalformedJson() throws Exception {

            mockMvc.perform(put("/api/tasks/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            title": "Learn Spring Boot",
                            "status":
                         """))
            .andExpect(status().isBadRequest());

            verify(taskService, never())
                .updateTask(eq(1L), any(UpdateTaskRequest.class));
    }

    @Test
    void shouldReturnMalformedJsonErrorResponse() throws Exception {

            mockMvc.perform(post("/api/tasks")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                            {
                                "title":
                            """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("JSON Structure is malfunctioned"))
                .andExpect(jsonPath("$.messages").isArray());

            verify(taskService, never())
                .createTask(any(CreateTaskRequest.class));
    }

    @Test
    void shouldReturnValidationErrorMessageWhenTitleIsMissing() throws Exception {

            mockMvc.perform(post("/api/tasks")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                            {
                                "description": "Learn MockMvc testing",
                                "status": "PENDING"
                            }
                            """))
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.status").value(400))
                    .andExpect(jsonPath("$.error").value("Bad Request"))
                    .andExpect(jsonPath("$.messages").isArray())
                    .andExpect(jsonPath("$.messages").value(
                         org.hamcrest.Matchers.hasItem("Title cannot be blank")
            ));

            verify(taskService, never())
                    .createTask(any(CreateTaskRequest.class));
    }
}
