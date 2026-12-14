package backend_engineering_lab.common.interceptor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RequestTimingInterceptor implements HandlerInterceptor {

	private static final Logger log = LoggerFactory.getLogger(RequestTimingInterceptor.class);
	private static final String START_TIME = "requestStartTime";

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
		request.setAttribute(START_TIME, System.currentTimeMillis());
		log.info("[Interceptor - preHandle] {} {}", request.getMethod(), request.getRequestURI());
		return true;
	}

	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			ModelAndView modelAndView) {
		log.info("[Interceptor - postHandle] Controller xử lý xong, chuẩn bị trả response");
	}

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
		Object startTimeObj = request.getAttribute(START_TIME);
		if (startTimeObj instanceof Long startTime) {
			long duration = System.currentTimeMillis() - startTime;
			log.info("[Interceptor - afterCompletion] {} {} | Status: {} | Thời gian: {} ms",
					request.getMethod(), request.getRequestURI(), response.getStatus(), duration);
		}
	}
}