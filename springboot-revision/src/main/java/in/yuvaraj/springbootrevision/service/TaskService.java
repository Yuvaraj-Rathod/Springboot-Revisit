package in.yuvaraj.springbootrevision.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.yuvaraj.springbootrevision.dto.CreateTaskRequest;
import in.yuvaraj.springbootrevision.dto.TaskResponse;
import in.yuvaraj.springbootrevision.entity.Task;
import in.yuvaraj.springbootrevision.exception.TaskNotFoundException;
import in.yuvaraj.springbootrevision.mapper.TaskMapper;
import in.yuvaraj.springbootrevision.repository.TaskRepository;
import jakarta.transaction.Transactional;

@Service
public class TaskService {
    
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    public TaskService(TaskRepository taskRepository,TaskMapper taskMapper){
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
    }

    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }

    public Task getTaskById(Long id){
        return taskRepository.findById(id)
            .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));
    }

    public TaskResponse createTask(CreateTaskRequest createTaskRequest){

        Task task = taskMapper.toEntity(createTaskRequest);
        TaskResponse response =  taskMapper.toResponse(taskRepository.save(task));
        return response;
    }

  @Transactional
public Task updateTask(Long id, Task updatedTask) {

    Task existingTask = taskRepository.findById(id)
            .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));

    existingTask.setTitle(updatedTask.getTitle());
    existingTask.setDescription(updatedTask.getDescription());
    existingTask.setStatus(updatedTask.getStatus());

    return existingTask;
}

    public void deleteTask(Long id){
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id : " + id));
        taskRepository.delete(task);
    }
}
