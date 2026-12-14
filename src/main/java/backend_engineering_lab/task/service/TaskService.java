package backend_engineering_lab.task.service;

import java.util.List;

import org.springframework.stereotype.Service;

import backend_engineering_lab.common.exception.TaskNotFoundException;
import backend_engineering_lab.task.dto.CreateTaskRequest;
import backend_engineering_lab.task.dto.TaskResponse;
import backend_engineering_lab.task.dto.UpdateTaskRequest;
import backend_engineering_lab.task.entity.Task;
import backend_engineering_lab.task.mapper.TaskMapper;
import backend_engineering_lab.task.repository.TaskRepository;

@Service
public class TaskService {

	private final TaskRepository taskRepository;

	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}

	public TaskResponse createTask(CreateTaskRequest request) {
		Task task = TaskMapper.toEntity(request);
		Task saved = taskRepository.save(task);
		return TaskMapper.toResponse(saved);
	}

	public List<TaskResponse> getAllTasks() {
		return taskRepository.findAll()
				.stream()
				.map(TaskMapper::toResponse)
				.toList();
	}

	public TaskResponse getTaskById(Long id) {
		Task task = findTaskEntityById(id);
		return TaskMapper.toResponse(task);
	}

	public TaskResponse updateTask(Long id, UpdateTaskRequest request) {
		Task existingTask = findTaskEntityById(id);
		existingTask.setTitle(request.getTitle());
		existingTask.setDescription(request.getDescription());
		existingTask.setCompleted(request.getCompleted());

		Task updated = taskRepository.save(existingTask);
		return TaskMapper.toResponse(updated);
	}

	public void deleteTask(Long id) {
		Task existingTask = findTaskEntityById(id);
		taskRepository.delete(existingTask);
	}

	private Task findTaskEntityById(Long id) {
		return taskRepository.findById(id)
				.orElseThrow(() -> new TaskNotFoundException("Không tìm thấy Task với id = " + id));
	}
}