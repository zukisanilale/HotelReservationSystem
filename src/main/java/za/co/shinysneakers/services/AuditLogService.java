package za.co.shinysneakers.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.co.shinysneakers.domain.AuditLog;
import za.co.shinysneakers.domain.User;
import za.co.shinysneakers.repositories.AuditLogRepository;

import java.util.List;

@Service
public class AuditLogService implements IAuditLogService {

    private final AuditLogRepository repository;

    @Autowired
    public AuditLogService(AuditLogRepository repository) {
        this.repository = repository;
    }

    @Override
    public AuditLog create(AuditLog auditLog) {
        return repository.save(auditLog);
    }

    @Override
    public AuditLog read(Long auditId) {
        return repository.findById(auditId).orElse(null);
    }

    @Override
    public List<AuditLog> getAll() {
        return repository.findAll();
    }

    @Override
    public List<AuditLog> findByPerformedBy(User user) {
        return List.of();
    }


}
