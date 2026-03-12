package za.co.shinysneakers.domain;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "payment_id")
    private Long paymentId;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;

    @Column(name = "amount")
    private Double amount;

    @Column(name = "payment_date")
    private LocalDateTime paymentDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status")
    private PaymentStatus paymentStatus;

    protected Payment() {}

    private Payment(Builder builder) {
        this.paymentId = builder.paymentId;
        this.booking = builder.booking;
        this.amount = builder.amount;
        this.paymentDate = builder.paymentDate;
        this.paymentStatus = builder.paymentStatus;
    }

    public Long getPaymentId() { return paymentId; }
    public Booking getBooking() { return booking; }
    public Double getAmount() { return amount; }
    public LocalDateTime getPaymentDate() { return paymentDate; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; }

    @Override
    public String toString() {
        return "Payment{" +
                "paymentId=" + paymentId +
                ", booking=" + booking.getBookingId() +
                ", amount=" + amount +
                ", status=" + paymentStatus +
                '}';
    }

    public Long getId() {
        return paymentId;
    }

    public static class Builder {
        private Long paymentId;
        private Booking booking;
        private Double amount;
        private LocalDateTime paymentDate;
        private PaymentStatus paymentStatus;

        public Builder setPaymentId(Long paymentId) { this.paymentId = paymentId; return this; }
        public Builder setBooking(Booking booking) { this.booking = booking; return this; }
        public Builder setAmount(Double amount) { this.amount = amount; return this; }
        public Builder setPaymentDate(LocalDateTime paymentDate) { this.paymentDate = paymentDate; return this; }
        public Builder setPaymentStatus(PaymentStatus paymentStatus) { this.paymentStatus = paymentStatus; return this; }

        public Builder copy(Payment payment) {
            this.paymentId = payment.paymentId;
            this.booking = payment.booking;
            this.amount = payment.amount;
            this.paymentDate = payment.paymentDate;
            this.paymentStatus = payment.paymentStatus;
            return this;
        }

        public Payment build() { return new Payment(this); }
    }

    public enum PaymentStatus { PAID, PENDING, FAILED }
}