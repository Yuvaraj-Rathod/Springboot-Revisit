package in.yuvaraj.springbootrevision.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.yuvaraj.springbootrevision.entity.Task;
import in.yuvaraj.springbootrevision.exception.TaskNotFoundException;
import in.yuvaraj.springbootrevision.repository.TaskRepository;
import jakarta.transaction.Transactional;

@Service
public class TaskService {
    
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }

    public Task getTaskById(Long id){
        return taskRepository.findById(id)
            .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));
    }

    public Task createTask(Task task){
        return taskRepository.save(task);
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
