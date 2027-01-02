package backend_engineering_lab.security.demo;

import java.util.List;

public record MeResponse(
		Long userId,
		String email,
		List<String> authorities,
		boolean authenticated,
		String authClassName,
		String threadName,
		String traceId) {
}
