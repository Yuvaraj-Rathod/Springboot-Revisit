
package in.yuvaraj.springbootrevision;

import org.springframework.context.ApplicationContext;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import in.yuvaraj.springbootrevision.repository.TaskRepository;
import in.yuvaraj.springbootrevision.entity.Task;

@SpringBootApplication
public class SpringbootRevisionApplication {

    public static void main(String[] args) {
       ApplicationContext context = 
            SpringApplication.run(SpringbootRevisionApplication.class,args);
       TaskRepository taskRepository = 
            context.getBean(TaskRepository.class);

        List<Task> tasks = taskRepository.findAll();

        System.out.println(tasks);
            System.out.println(taskRepository.getClass().getName());
    }
}
