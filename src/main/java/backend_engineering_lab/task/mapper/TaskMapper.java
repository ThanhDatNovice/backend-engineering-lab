package backend_engineering_lab.task.mapper;

import backend_engineering_lab.task.dto.CreateTaskRequest;
import backend_engineering_lab.task.dto.TaskResponse;
import backend_engineering_lab.task.entity.Task;

public class TaskMapper {

	private TaskMapper() {
	}

	public static Task toEntity(CreateTaskRequest request) {
		if (request == null) {
			return null;
		}
		Task task = new Task();
		task.setTitle(request.getTitle());
		task.setDescription(request.getDescription());
		task.setCompleted(false);
		return task;
	}

	public static TaskResponse toResponse(Task task) {
		if (task == null) {
			return null;
		}
		TaskResponse response = new TaskResponse();
		response.setId(task.getId());
		response.setTitle(task.getTitle());
		response.setDescription(task.getDescription());
		// Lưu ý: Nếu field completed trong Entity Task của bạn là kiểu nguyên thủy boolean,
		// hãy đổi task.getCompleted() thành task.isCompleted()
		response.setCompleted(task.isCompleted());
		return response;
	}
}