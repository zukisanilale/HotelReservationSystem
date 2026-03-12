package za.co.shinysneakers.services;

import za.co.shinysneakers.domain.AuditLog;
import za.co.shinysneakers.domain.User;
import java.util.List;

public interface IAuditLogService {

    AuditLog create(AuditLog auditLog);

    AuditLog read(Long auditId);

    List<AuditLog> getAll();

    List<AuditLog> findByPerformedBy(User user);
}
