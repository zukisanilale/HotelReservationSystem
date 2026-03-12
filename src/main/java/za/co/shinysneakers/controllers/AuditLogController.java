package za.co.shinysneakers.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.co.shinysneakers.domain.AuditLog;
import za.co.shinysneakers.domain.User;
import za.co.shinysneakers.services.IAuditLogService;

import java.util.List;

@RestController
@RequestMapping("/api/audit-logs")
@CrossOrigin(origins = "http://localhost:3000")
public class AuditLogController {

    private final IAuditLogService service;

    @Autowired
    public AuditLogController(IAuditLogService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<AuditLog> create(@RequestBody AuditLog auditLog) {
        return ResponseEntity.ok(service.create(auditLog));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuditLog> read(@PathVariable Long id) {
        AuditLog log = service.read(id);
        if (log != null) return ResponseEntity.ok(log);
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/all")
    public ResponseEntity<List<AuditLog>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @PostMapping("/user")
    public ResponseEntity<List<AuditLog>> findByPerformedBy(@RequestBody User user) {
        return ResponseEntity.ok(service.findByPerformedBy(user));
    }
}
