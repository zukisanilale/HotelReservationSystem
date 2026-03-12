package za.co.shinysneakers.domain;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_log")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "audit_id")
    private Long auditId;

    @Column(name = "action")
    private String action;

    @ManyToOne
    @JoinColumn(name = "performed_by")
    private User performedBy;

    @Column(name = "timestamp")
    private LocalDateTime timestamp;

    protected AuditLog() {}

    private AuditLog(Builder builder) {
        this.auditId = builder.auditId;
        this.action = builder.action;
        this.performedBy = builder.performedBy;
        this.timestamp = builder.timestamp;
    }

    public Long getAuditId() { return auditId; }
    public String getAction() { return action; }
    public User getPerformedBy() { return performedBy; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return "AuditLog{" +
                "auditId=" + auditId +
                ", action='" + action + '\'' +
                ", performedBy=" + performedBy.getFirstName() +
                ", timestamp=" + timestamp +
                '}';
    }

    public static class Builder {
        private Long auditId;
        private String action;
        private User performedBy;
        private LocalDateTime timestamp;

        public Builder setAuditId(Long auditId) { this.auditId = auditId; return this; }
        public Builder setAction(String action) { this.action = action; return this; }
        public Builder setPerformedBy(User performedBy) { this.performedBy = performedBy; return this; }
        public Builder setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; return this; }

        public Builder copy(AuditLog log) {
            this.auditId = log.auditId;
            this.action = log.action;
            this.performedBy = log.performedBy;
            this.timestamp = log.timestamp;
            return this;
        }

        public AuditLog build() { return new AuditLog(this); }
    }
}
