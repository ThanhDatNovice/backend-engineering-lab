package backend_engineering_lab.common.response;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@RestControllerAdvice(basePackages = "backend_engineering_lab")
public class GlobalResponseAdvice implements ResponseBodyAdvice<Object> {

	private static final Logger log = LoggerFactory.getLogger(GlobalResponseAdvice.class);

	@Override
	public boolean supports(MethodParameter returnType,
			Class<? extends HttpMessageConverter<?>> converterType) {
		return !StringHttpMessageConverter.class.isAssignableFrom(converterType);
	}

	@Override
	public Object beforeBodyWrite(Object body,
			MethodParameter returnType,
			MediaType selectedContentType,
			Class<? extends HttpMessageConverter<?>> selectedConverterType,
			ServerHttpRequest request,
			ServerHttpResponse response) {

		int statusCode = HttpStatus.OK.value();
		if (response instanceof ServletServerHttpResponse servletResponse) {
			statusCode = servletResponse.getServletResponse().getStatus();
		}

		// 1. Giữ nguyên nếu body rỗng, 204 No Content hoặc đang là response lỗi (4xx / 5xx)
		if (body == null || statusCode == HttpStatus.NO_CONTENT.value() || statusCode >= 400) {
			return body;
		}

		// 2. Chống bọc chồng 2 lớp nếu body đã là RestResponse
		if (body instanceof RestResponse<?>) {
			log.info("[ResponseBodyAdvice] Body đã là RestResponse -> giữ nguyên");
			return body;
		}

		// 3. Đọc câu message riêng từ @ApiMessage nếu method có khai báo
		ApiMessage apiMessage = returnType.getMethodAnnotation(ApiMessage.class);
		String message = (apiMessage != null && !apiMessage.value().isBlank())
				? apiMessage.value()
				: "Gọi API thành công";

		RestResponse<Object> res = new RestResponse<>();
		res.setStatusCode(statusCode);
		res.setError(null);
		res.setMessage(message);
		res.setData(body);

		log.info("[ResponseBodyAdvice] Tự động bọc {} vào RestResponse (status={}, message='{}')",
				body.getClass().getSimpleName(), statusCode, message);
		return res;
	}
}
