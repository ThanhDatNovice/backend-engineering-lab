package backend_engineering_lab.task.dto;

import backend_engineering_lab.task.validation.ValidTaskTitle;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UpdateTaskRequest {

	@NotBlank(message = "Tiêu đề Task không được để trống")
	@Size(max = 100, message = "Tiêu đề Task tối đa 100 ký tự")
	@ValidTaskTitle
	private String title;

	@Size(max = 500, message = "Mô tả Task tối đa 500 ký tự")
	private String description;

	@NotNull(message = "Trạng thái hoàn thành (completed) không được để trống")
	private Boolean completed;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Boolean getCompleted() {
		return completed;
	}

	public void setCompleted(Boolean completed) {
		this.completed = completed;
	}
}
