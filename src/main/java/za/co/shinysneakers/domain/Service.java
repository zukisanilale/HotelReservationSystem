package za.co.shinysneakers.domain;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "services")
public class Service {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "service_id")
    private Long serviceId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "price")
    private Double price;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    protected Service() {}

    private Service(Builder builder) {
        this.serviceId = builder.serviceId;
        this.name = builder.name;
        this.description = builder.description;
        this.price = builder.price;
        this.createdAt = builder.createdAt;
    }

    public Long getServiceId() { return serviceId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Double getPrice() { return price; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return "Service{" +
                "serviceId=" + serviceId +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }

    public Long getId() {
        return serviceId;
    }

    public static class Builder {
        private Long serviceId;
        private String name;
        private String description;
        private Double price;
        private LocalDateTime createdAt;

        public Builder setServiceId(Long serviceId) { this.serviceId = serviceId; return this; }
        public Builder setName(String name) { this.name = name; return this; }
        public Builder setDescription(String description) { this.description = description; return this; }
        public Builder setPrice(Double price) { this.price = price; return this; }
        public Builder setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public Builder copy(Service service) {
            this.serviceId = service.serviceId;
            this.name = service.name;
            this.description = service.description;
            this.price = service.price;
            this.createdAt = service.createdAt;
            return this;
        }

        public Service build() { return new Service(this); }
    }
}