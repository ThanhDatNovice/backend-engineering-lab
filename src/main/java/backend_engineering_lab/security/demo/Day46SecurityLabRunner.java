package backend_engineering_lab.security.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import backend_engineering_lab.user.entity.User;
import backend_engineering_lab.user.repository.UserRepository;

@Component
public class Day46SecurityLabRunner implements CommandLineRunner {

	private static final Logger log = LoggerFactory.getLogger(Day46SecurityLabRunner.class);

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final UserDetailsService userDetailsService;

	public Day46SecurityLabRunner(
			UserRepository userRepository,
			PasswordEncoder passwordEncoder,
			UserDetailsService userDetailsService) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.userDetailsService = userDetailsService;
	}

	@Override
	public void run(String... args) {
		// 1. Seed 3 tài khoản mẫu (an toàn khi DevTools restart nhiều lần)
		String rawPassword = "123456"; // Chỉ dùng để test ở Mini Lab local
		seedUserIfMissing("ngan@lab.com", rawPassword, "ROLE_USER", true, true);
		seedUserIfMissing("locked@lab.com", rawPassword, "ROLE_USER", true, false);
		seedUserIfMissing("disabled@lab.com", rawPassword, "ROLE_USER", false, true);

		// 2. Kiểm chứng BCrypt (cùng mật khẩu nhưng tạo 2 chuỗi hash khác nhau vì salt ngẫu nhiên)
		log.info("=== [DAY 46] KIEM CHUNG BCRYPT ===");
		String hash1 = passwordEncoder.encode(rawPassword);
		String hash2 = passwordEncoder.encode(rawPassword);
		log.info("hash1 ({} ky tu): {}", hash1.length(), hash1);
		log.info("hash2 ({} ky tu): {}", hash2.length(), hash2);
		log.info("hash1.equals(hash2) = {}", hash1.equals(hash2));
		log.info("matches(123456, hash1) = {}", passwordEncoder.matches(rawPassword, hash1));
		log.info("matches(sai-pass, hash1) = {}", passwordEncoder.matches("sai-pass", hash1));

		// 3. Kiểm chứng UserDetailsService
		log.info("=== [DAY 46] KIEM CHUNG USER DETAILS SERVICE ===");
		UserDetails loaded = userDetailsService.loadUserByUsername("ngan@lab.com");
		log.info("Load thanh cong: username={}, authorities={}, enabled={}, accountNonLocked={}, matchesDb={}",
				loaded.getUsername(),
				loaded.getAuthorities(),
				loaded.isEnabled(),
				loaded.isAccountNonLocked(),
				passwordEncoder.matches(rawPassword, loaded.getPassword()));

		try {
			userDetailsService.loadUserByUsername("khong-co@lab.com");
			log.warn("Khong dung mong doi: khong nem UsernameNotFoundException");
		} catch (UsernameNotFoundException ex) {
			log.info("Dung mong doi - nem UsernameNotFoundException: {}", ex.getMessage());
		}
	}

	private void seedUserIfMissing(
			String email,
			String rawPassword,
			String role,
			boolean enabled,
			boolean accountNonLocked) {
		if (userRepository.existsByEmail(email)) {
			log.info("Da co san tai khoan: {} (bo qua seed)", email);
			return;
		}
		String hashedPassword = passwordEncoder.encode(rawPassword);
		User user = new User(email, hashedPassword, role, enabled, accountNonLocked);
		userRepository.save(user);
		log.info("Da seed tai khoan mau: {} (enabled={}, accountNonLocked={})",
				email, enabled, accountNonLocked);
	}
}
