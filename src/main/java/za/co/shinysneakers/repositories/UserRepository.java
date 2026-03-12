package za.co.shinysneakers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import za.co.shinysneakers.domain.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmailIgnoreCase(String email);
}