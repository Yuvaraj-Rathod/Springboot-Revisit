package in.yuvaraj.springbootrevision.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.yuvaraj.springbootrevision.entity.Task;
import in.yuvaraj.springbootrevision.repository.TaskRepository;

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
        return taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }

    public Task createTask(Task task){
        return taskRepository.save(task);
    }

    public Task updateTask(Long id){

        Task task = taskRepository.findById(id).orElseThrow();
        task.setTitle("read Spring boot fundamentals");
        task.setDescription("read Spring boot fundamentals");
        task.setStatus("READY TO COMPLETE");
        
        return task;
    }

    public void deleteTask(Long id){
        Task task = taskRepository.findById(id).orElseThrow();

        taskRepository.delete(task);
    }
}
