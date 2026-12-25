
package in.yuvaraj.springbootrevision.mapper;

import org.springframework.stereotype.Component;

import in.yuvaraj.springbootrevision.dto.CreateTaskRequest;
import in.yuvaraj.springbootrevision.dto.TaskResponse;
import in.yuvaraj.springbootrevision.dto.UpdateTaskRequest;
import in.yuvaraj.springbootrevision.entity.Task;

@Component
public class TaskMapper {

    // Request DTO → Entity
    public Task toEntity(CreateTaskRequest request) {
        return new Task(
            request.getTitle(),
            request.getDescription(),
            request.getStatus()
        );
    }

    // Entity → Response DTO
    public TaskResponse toResponse(Task task) {
        return new TaskResponse(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getStatus()
        );
    }

    public void toUpdate(UpdateTaskRequest request, Task task){
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
    }

}
