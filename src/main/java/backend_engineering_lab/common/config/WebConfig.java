package backend_engineering_lab.common.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import backend_engineering_lab.common.interceptor.RequestTimingInterceptor;

@Configuration
public class WebConfig implements WebMvcConfigurer {

	private final RequestTimingInterceptor requestTimingInterceptor;

	public WebConfig(RequestTimingInterceptor requestTimingInterceptor) {
		this.requestTimingInterceptor = requestTimingInterceptor;
	}

	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(requestTimingInterceptor).addPathPatterns("/api/**");
	}
}