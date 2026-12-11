package backend_engineering_lab.task.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateTaskRequest {
	@NotBlank(message = "Tiêu đề không được để trống")
	@Size(min = 3, max = 100, message = "Tiêu đề phải từ 3 đến 100 ký tự")
	private String title;
	
	@Size(max = 500, message = "Mô tả tối đa 500 ký tự")
	private String description;
	
	private boolean completed = false;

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

	public boolean isCompleted() {
		return completed;
	}

	public void setCompleted(boolean completed) {
		this.completed = completed;
	}
	
}
