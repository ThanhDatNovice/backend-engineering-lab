package backend_engineering_lab.common.exception;

import java.util.LinkedHashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import backend_engineering_lab.common.response.RestResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

	@ExceptionHandler(TaskNotFoundException.class)
	public ResponseEntity<RestResponse<Void>> handleTaskNotFound(TaskNotFoundException ex) {
		log.warn("[TaskNotFound] {}", ex.getMessage());
		return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage());
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<RestResponse<Void>> handleValidationExceptions(MethodArgumentNotValidException ex) {
		Map<String, String> errors = new LinkedHashMap<>();

		for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
			String msg = (fieldError.getDefaultMessage() != null)
					? fieldError.getDefaultMessage()
					: "Giá trị không hợp lệ";
			errors.merge(fieldError.getField(), msg, (oldMsg, newMsg) -> oldMsg + "; " + newMsg);
		}

		for (ObjectError globalError : ex.getBindingResult().getGlobalErrors()) {
			String msg = (globalError.getDefaultMessage() != null)
					? globalError.getDefaultMessage()
					: "Dữ liệu không hợp lệ";
			errors.merge(globalError.getObjectName(), msg, (oldMsg, newMsg) -> oldMsg + "; " + newMsg);
		}

		log.warn("[Validation] Dữ liệu không hợp lệ: {}", errors);
		return buildErrorResponse(HttpStatus.BAD_REQUEST, errors);
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<RestResponse<Void>> handleMalformedJson(HttpMessageNotReadableException ex) {
		log.warn("[MalformedJSON] Không đọc được JSON request body: {}", ex.getMessage());
		return buildErrorResponse(HttpStatus.BAD_REQUEST,
				"Dữ liệu JSON gửi lên không đúng định dạng hoặc bị thiếu.");
	}

	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<RestResponse<Void>> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
		String expectedType = (ex.getRequiredType() != null)
				? ex.getRequiredType().getSimpleName()
				: "đúng kiểu dữ liệu";
		String message = String.format(
				"Tham số '%s' với giá trị '%s' không hợp lệ (cần kiểu %s).",
				ex.getName(), ex.getValue(), expectedType);

		log.warn("[TypeMismatch] {}", message);
		return buildErrorResponse(HttpStatus.BAD_REQUEST, message);
	}

	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<RestResponse<Void>> handleMethodNotSupported(HttpRequestMethodNotSupportedException ex) {
		String supported = (ex.getSupportedHttpMethods() != null && !ex.getSupportedHttpMethods().isEmpty())
				? " Các method được hỗ trợ: " + ex.getSupportedHttpMethods() + "."
				: "";
		String message = "HTTP method '" + ex.getMethod() + "' không được hỗ trợ cho đường dẫn này." + supported;

		log.warn("[MethodNotSupported] {}", message);
		return buildErrorResponse(HttpStatus.METHOD_NOT_ALLOWED, message);
	}

	@ExceptionHandler(NoResourceFoundException.class)
	public ResponseEntity<RestResponse<Void>> handleNoResourceFound(NoResourceFoundException ex) {
		String rawPath = ex.getResourcePath();
		String displayPath = (rawPath == null || rawPath.isBlank())
				? "/"
				: (rawPath.startsWith("/") ? rawPath : "/" + rawPath);
		String message = "Không tìm thấy đường dẫn: " + displayPath;

		log.warn("[NotFound] {} {}", ex.getHttpMethod(), displayPath);
		return buildErrorResponse(HttpStatus.NOT_FOUND, message);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<RestResponse<Void>> handleGeneralException(Exception ex) {
		log.error("Unexpected error occurred", ex);
		return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR,
				"Đã xảy ra lỗi hệ thống, vui lòng thử lại sau.");
	}

	private ResponseEntity<RestResponse<Void>> buildErrorResponse(HttpStatus status, Object message) {
		RestResponse<Void> res = new RestResponse<>();
		res.setStatusCode(status.value());
		res.setError(status.getReasonPhrase());
		res.setMessage(message);
		res.setData(null);

		return ResponseEntity.status(status).body(res);
	}
}
