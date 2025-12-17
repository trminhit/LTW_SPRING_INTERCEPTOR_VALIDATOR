package ltwebct4.repository;

import ltwebct4.entity.User;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
	// Tìm user bằng username
    Optional<User> findByUsername(String username);
}