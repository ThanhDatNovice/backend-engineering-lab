package backend_engineering_lab.task.validation;

import java.util.List;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class TaskTitleValidator implements ConstraintValidator<ValidTaskTitle, String> {

	private static final List<String> BANNED_KEYWORDS = List.of("spam", "test", "nháp");

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		if (value == null || value.isBlank()) {
			return true;
		}

		String normalized = value.toLowerCase();
		for (String keyword : BANNED_KEYWORDS) {
			if (normalized.contains(keyword)) {
				return false;
			}
		}

		return true;
	}
}
