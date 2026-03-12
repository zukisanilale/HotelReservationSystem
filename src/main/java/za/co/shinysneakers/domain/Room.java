package za.co.shinysneakers.domain;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "room_id")
    private Long roomId;

    @Column(name = "room_number", nullable = false)
    private String roomNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private RoomType type;

    @Column(name = "price", nullable = false)
    private Double price;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private RoomStatus status;

    @Column(name = "description")
    private String description;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    protected Room() {}

    private Room(Builder builder) {
        this.roomId = builder.roomId;
        this.roomNumber = builder.roomNumber;
        this.type = builder.type;
        this.price = builder.price;
        this.status = builder.status;
        this.description = builder.description;
        this.createdAt = builder.createdAt;
        this.updatedAt = builder.updatedAt;
    }

    public Long getRoomId() { return roomId; }
    public String getRoomNumber() { return roomNumber; }
    public RoomType getType() { return type; }
    public Double getPrice() { return price; }
    public RoomStatus getStatus() { return status; }
    public String getDescription() { return description; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    @Override
    public String toString() {
        return "Room{" +
                "roomId=" + roomId +
                ", roomNumber='" + roomNumber + '\'' +
                ", type=" + type +
                ", status=" + status +
                '}';
    }

    public Long getId() {
        return roomId;
    }

    public static class Builder {
        private Long roomId;
        private String roomNumber;
        private RoomType type;
        private Double price;
        private RoomStatus status;
        private String description;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public Builder setRoomId(Long roomId) { this.roomId = roomId; return this; }
        public Builder setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; return this; }
        public Builder setType(RoomType type) { this.type = type; return this; }
        public Builder setPrice(Double price) { this.price = price; return this; }
        public Builder setStatus(RoomStatus status) { this.status = status; return this; }
        public Builder setDescription(String description) { this.description = description; return this; }
        public Builder setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public Builder copy(Room room) {
            this.roomId = room.roomId;
            this.roomNumber = room.roomNumber;
            this.type = room.type;
            this.price = room.price;
            this.status = room.status;
            this.description = room.description;
            this.createdAt = room.createdAt;
            this.updatedAt = room.updatedAt;
            return this;
        }

        public Room build() { return new Room(this); }
    }

    public enum RoomType { SINGLE, DOUBLE, SUITE }
    public enum RoomStatus { AVAILABLE, BOOKED, MAINTENANCE }
}
