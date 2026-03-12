package za.co.shinysneakers.domain;


import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")
    private Long bookingId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    @Column(name = "check_in_date")
    private LocalDate checkInDate;

    @Column(name = "check_out_date")
    private LocalDate checkOutDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private BookingStatus status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    protected Booking() {}

    private Booking(Builder builder) {
        this.bookingId = builder.bookingId;
        this.user = builder.user;
        this.room = builder.room;
        this.checkInDate = builder.checkInDate;
        this.checkOutDate = builder.checkOutDate;
        this.status = builder.status;
        this.createdAt = builder.createdAt;
        this.updatedAt = builder.updatedAt;
    }

    public Long getBookingId() { return bookingId; }
    public User getUser() { return user; }
    public Room getRoom() { return room; }
    public LocalDate getCheckInDate() { return checkInDate; }
    public LocalDate getCheckOutDate() { return checkOutDate; }
    public BookingStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", user=" + user.getFirstName() +
                ", room=" + room.getRoomNumber() +
                ", status=" + status +
                '}';
    }

    public Long getId() {
        return bookingId;
    }

    public static class Builder {
        private Long bookingId;
        private User user;
        private Room room;
        private LocalDate checkInDate;
        private LocalDate checkOutDate;
        private BookingStatus status;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public Builder setBookingId(Long bookingId) { this.bookingId = bookingId; return this; }
        public Builder setUser(User user) { this.user = user; return this; }
        public Builder setRoom(Room room) { this.room = room; return this; }
        public Builder setCheckInDate(LocalDate checkInDate) { this.checkInDate = checkInDate; return this; }
        public Builder setCheckOutDate(LocalDate checkOutDate) { this.checkOutDate = checkOutDate; return this; }
        public Builder setStatus(BookingStatus status) { this.status = status; return this; }
        public Builder setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public Builder copy(Booking booking) {
            this.bookingId = booking.bookingId;
            this.user = booking.user;
            this.room = booking.room;
            this.checkInDate = booking.checkInDate;
            this.checkOutDate = booking.checkOutDate;
            this.status = booking.status;
            this.createdAt = booking.createdAt;
            this.updatedAt = booking.updatedAt;
            return this;
        }

        public Booking build() { return new Booking(this); }
    }

    public enum BookingStatus { BOOKED, CANCELLED, COMPLETED }
}
