package backend_engineering_lab.task.service;

import org.springframework.stereotype.Service;

import backend_engineering_lab.common.exception.TaskNotFoundException;
import backend_engineering_lab.task.dto.CreateTaskRequest;
import backend_engineering_lab.task.entity.Task;
import backend_engineering_lab.task.repository.TaskRepository;

@Service
public class TaskService {

	private final TaskRepository taskRepository;

	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}

	public Task createTask(CreateTaskRequest request) {
		Task task = new Task();
		task.setTitle(request.getTitle());
		task.setDescription(request.getDescription());
		task.setCompleted(request.isCompleted());

		return taskRepository.save(task);
	}

	public Task getTaskById(Long id) {
		return taskRepository.findById(id)
				.orElseThrow(() -> new TaskNotFoundException("Không tìm thấy Task với id = " + id));
	}
}