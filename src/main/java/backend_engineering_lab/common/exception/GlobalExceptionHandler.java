package backend_engineering_lab.common.exception;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import backend_engineering_lab.common.response.RestResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

	@ExceptionHandler(TaskNotFoundException.class)
	public ResponseEntity<RestResponse<Void>> handleTaskNotFound(TaskNotFoundException ex) {
		RestResponse<Void> res = new RestResponse<>();
		res.setStatusCode(HttpStatus.NOT_FOUND.value());
		res.setError("Not Found");
		res.setMessage(ex.getMessage());
		res.setData(null);
		res.setTraceId(MDC.get("traceId"));

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(res);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<RestResponse<Void>> handleValidationExceptions(MethodArgumentNotValidException ex) {
		Map<String, String> errors = new HashMap<>();
		for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
			errors.put(fieldError.getField(), fieldError.getDefaultMessage());
		}

		RestResponse<Void> res = new RestResponse<>();
		res.setStatusCode(HttpStatus.BAD_REQUEST.value());
		res.setError("Bad Request");
		res.setMessage(errors);
		res.setData(null);
		res.setTraceId(MDC.get("traceId"));

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<RestResponse<Void>> handleGeneralException(Exception ex) {
		log.error("Unexpected error occurred", ex);

		RestResponse<Void> res = new RestResponse<>();
		res.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
		res.setError("Internal Server Error");
		res.setMessage("Đã xảy ra lỗi hệ thống, vui lòng thử lại sau.");
		res.setData(null);
		res.setTraceId(MDC.get("traceId"));

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(res);
	}
}