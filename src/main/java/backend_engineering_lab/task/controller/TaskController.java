package backend_engineering_lab.task.controller;

import java.util.List;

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

import backend_engineering_lab.common.response.RestResponse;
import backend_engineering_lab.task.dto.CreateTaskRequest;
import backend_engineering_lab.task.dto.TaskResponse;
import backend_engineering_lab.task.dto.UpdateTaskRequest;
import backend_engineering_lab.task.service.TaskService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

	private final TaskService taskService;

	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}

	@PostMapping
	public ResponseEntity<RestResponse<TaskResponse>> create(@Valid @RequestBody CreateTaskRequest request) {
		TaskResponse saved = taskService.createTask(request);

		RestResponse<TaskResponse> res = new RestResponse<>();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setError(null);
		res.setMessage("Tạo Task thành công");
		res.setData(saved);

		return ResponseEntity.status(HttpStatus.CREATED).body(res);
	}

	@GetMapping
	public ResponseEntity<RestResponse<List<TaskResponse>>> getAll() {
		List<TaskResponse> tasks = taskService.getAllTasks();

		RestResponse<List<TaskResponse>> res = new RestResponse<>();
		res.setStatusCode(HttpStatus.OK.value());
		res.setError(null);
		res.setMessage("Lấy danh sách Task thành công");
		res.setData(tasks);

		return ResponseEntity.ok(res);
	}

	@GetMapping("/{id}")
	public ResponseEntity<RestResponse<TaskResponse>> getById(@PathVariable Long id) {
		TaskResponse task = taskService.getTaskById(id);

		RestResponse<TaskResponse> res = new RestResponse<>();
		res.setStatusCode(HttpStatus.OK.value());
		res.setError(null);
		res.setMessage("Lấy thông tin Task thành công");
		res.setData(task);

		return ResponseEntity.ok(res);
	}

	@PutMapping("/{id}")
	public ResponseEntity<RestResponse<TaskResponse>> update(@PathVariable Long id,
			@Valid @RequestBody UpdateTaskRequest request) {
		TaskResponse updated = taskService.updateTask(id, request);

		RestResponse<TaskResponse> res = new RestResponse<>();
		res.setStatusCode(HttpStatus.OK.value());
		res.setError(null);
		res.setMessage("Cập nhật Task thành công");
		res.setData(updated);

		return ResponseEntity.ok(res);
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