package backend_engineering_lab.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import backend_engineering_lab.user.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByEmail(String email);

	boolean existsByEmail(String email);
}
