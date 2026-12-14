package backend_engineering_lab.task.service;

import java.util.List;

import org.springframework.stereotype.Service;

import backend_engineering_lab.common.exception.TaskNotFoundException;
import backend_engineering_lab.task.dto.CreateTaskRequest;
import backend_engineering_lab.task.dto.UpdateTaskRequest;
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
		task.setCompleted(false);
		return taskRepository.save(task);
	}

	public List<Task> getAllTasks() {
		return taskRepository.findAll();
	}

	public Task getTaskById(Long id) {
		return taskRepository.findById(id)
				.orElseThrow(() -> new TaskNotFoundException("Không tìm thấy Task với id = " + id));
	}

	public Task updateTask(Long id, UpdateTaskRequest request) {
		Task existingTask = getTaskById(id);
		existingTask.setTitle(request.getTitle());
		existingTask.setDescription(request.getDescription());
		existingTask.setCompleted(request.getCompleted());
		return taskRepository.save(existingTask);
	}

	public void deleteTask(Long id) {
		Task existingTask = getTaskById(id);
		taskRepository.delete(existingTask);
	}
}