package backend_engineering_lab.task.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import backend_engineering_lab.task.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
}