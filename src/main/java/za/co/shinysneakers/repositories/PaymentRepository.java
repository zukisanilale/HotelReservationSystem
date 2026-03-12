package za.co.shinysneakers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import za.co.shinysneakers.domain.Payment;
import za.co.shinysneakers.domain.Payment.PaymentStatus;
import za.co.shinysneakers.domain.Booking;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByBooking(Booking booking);
    List<Payment> findByPaymentStatus(PaymentStatus status);
}
