package backend_engineering_lab.common.resolver;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.MethodParameter;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

public class ClientIdArgumentResolver implements HandlerMethodArgumentResolver {

	private static final Logger log = LoggerFactory.getLogger(ClientIdArgumentResolver.class);
	private static final String HEADER_NAME = "X-Client-Id";
	private static final String DEFAULT_CLIENT_ID = "unknown";

	@Override
	public boolean supportsParameter(MethodParameter parameter) {
		return parameter.hasParameterAnnotation(ClientId.class)
				&& String.class.equals(parameter.getParameterType());
	}

	@Override
	public Object resolveArgument(MethodParameter parameter,
			ModelAndViewContainer mavContainer,
			NativeWebRequest webRequest,
			WebDataBinderFactory binderFactory) {

		String clientId = webRequest.getHeader(HEADER_NAME);
		String resolved = (clientId == null || clientId.isBlank())
				? DEFAULT_CLIENT_ID
				: clientId.trim();

		log.info("[ArgumentResolver] Đọc header {} -> clientId = {}", HEADER_NAME, resolved);
		return resolved;
	}
}
