package backend_engineering_lab.security.demo;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import backend_engineering_lab.common.response.ApiMessage;
import backend_engineering_lab.security.userdetails.CustomUserDetails;

@RestController
@RequestMapping("/api/demo")
public class Day47SecurityContextController {

	private static final Logger log = LoggerFactory.getLogger(Day47SecurityContextController.class);

	@GetMapping("/me")
	@ApiMessage("Lay thong tin nguoi dung hien tai thanh cong")
	public MeResponse getCurrentUser() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		Long userId = null;
		String email = null;
		List<String> authorities = List.of();
		boolean authenticated = false;
		String authClassName = "null";

		if (auth != null) {
			authenticated = auth.isAuthenticated();
			authClassName = auth.getClass().getSimpleName();
			authorities = auth.getAuthorities().stream()
					.map(GrantedAuthority::getAuthority)
					.toList();

			Object principal = auth.getPrincipal();
			if (principal instanceof CustomUserDetails customUserDetails) {
				userId = customUserDetails.getUser().getId();
				email = customUserDetails.getUser().getEmail();
			} else {
				// Tránh ClassCastException nếu sau này endpoint mở public (principal = "anonymousUser")
				email = auth.getName();
			}
		}

		String threadName = Thread.currentThread().getName();
		String traceId = MDC.get("traceId");

		log.info("[DAY 47] /api/demo/me - thread={}, email={}, authClass={}, traceId={}",
				threadName, email, authClassName, traceId);

		return new MeResponse(
				userId,
				email,
				authorities,
				authenticated,
				authClassName,
				threadName,
				traceId);
	}
}
