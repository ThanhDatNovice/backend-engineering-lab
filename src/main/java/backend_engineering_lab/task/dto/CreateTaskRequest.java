package backend_engineering_lab.task.dto;

import backend_engineering_lab.task.validation.ValidTaskTitle;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateTaskRequest {

	@NotBlank(message = "Tiêu đề Task không được để trống")
	@Size(max = 100, message = "Tiêu đề Task tối đa 100 ký tự")
	@ValidTaskTitle
	private String title;

	@Size(max = 500, message = "Mô tả Task tối đa 500 ký tự")
	private String description;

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
}
