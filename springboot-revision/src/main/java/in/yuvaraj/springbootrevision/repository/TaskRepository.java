package in.yuvaraj.springbootrevision.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import in.yuvaraj.springbootrevision.entity.Task;

public interface TaskRepository extends JpaRepository<Task,Long> {  //We declare repositories as interfaces because they are impl by spring data jpa at runtime
                                    
}                                                                   
