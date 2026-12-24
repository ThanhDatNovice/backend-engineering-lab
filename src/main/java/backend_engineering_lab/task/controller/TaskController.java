package backend_engineering_lab.task.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import backend_engineering_lab.common.resolver.ClientId;
import backend_engineering_lab.common.response.ApiMessage;
import backend_engineering_lab.common.response.RestResponse;
import backend_engineering_lab.task.dto.CreateTaskRequest;
import backend_engineering_lab.task.dto.TaskResponse;
import backend_engineering_lab.task.dto.UpdateTaskRequest;
import backend_engineering_lab.task.service.TaskService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

	private static final Logger log = LoggerFactory.getLogger(TaskController.class);

	private final TaskService taskService;

	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}

	@PostMapping
	@ApiMessage("Tạo Task thành công")
	public ResponseEntity<TaskResponse> create(@Valid @RequestBody CreateTaskRequest request) {
		TaskResponse saved = taskService.createTask(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	@GetMapping
	@ApiMessage("Lấy danh sách Task thành công")
	public List<TaskResponse> getAll(@ClientId String clientId) {
		log.info("[TaskController] GET /api/tasks được gọi bởi clientId = {}", clientId);
		return taskService.getAllTasks();
	}

	@GetMapping("/{id}")
	@ApiMessage("Lấy thông tin Task thành công")
	public TaskResponse getById(@PathVariable Long id) {
		return taskService.getTaskById(id);
	}

	@PutMapping("/{id}")
	@ApiMessage("Cập nhật Task thành công")
	public TaskResponse update(@PathVariable Long id,
			@Valid @RequestBody UpdateTaskRequest request) {
		return taskService.updateTask(id, request);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		taskService.deleteTask(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/test-500")
	public ResponseEntity<RestResponse<Void>> testServerError() {
		throw new RuntimeException("Lỗi giả lập để kiểm tra GlobalExceptionHandler 500");
	}
}
