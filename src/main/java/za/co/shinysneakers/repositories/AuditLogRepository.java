package za.co.shinysneakers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import za.co.shinysneakers.domain.AuditLog;
import za.co.shinysneakers.domain.User;
import java.util.List;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    List<AuditLog> findByPerformedBy(User user);


}
