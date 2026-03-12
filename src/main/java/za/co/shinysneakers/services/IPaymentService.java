package za.co.shinysneakers.services;

import za.co.shinysneakers.domain.Payment;
import za.co.shinysneakers.domain.Payment.PaymentStatus;
import za.co.shinysneakers.domain.Booking;
import java.util.List;

public interface IPaymentService {

    Payment create(Payment payment);

    Payment read(Long paymentId);

    Payment update(Payment payment);

    boolean delete(Long paymentId);

    List<Payment> getAll();

    List<Payment> findByBooking(Booking booking);

    List<Payment> findByStatus(PaymentStatus status);
}
