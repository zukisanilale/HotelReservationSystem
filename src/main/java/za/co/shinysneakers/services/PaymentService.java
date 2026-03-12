package za.co.shinysneakers.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.co.shinysneakers.domain.Booking;
import za.co.shinysneakers.domain.Payment;
import za.co.shinysneakers.repositories.PaymentRepository;

import java.util.List;

@Service
public class PaymentService implements IPaymentService {

    private final PaymentRepository repository;

    @Autowired
    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Payment create(Payment payment) {
        return repository.save(payment);
    }

    @Override
    public Payment read(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Payment update(Payment payment) {
        if (repository.existsById(payment.getId())) {
            return repository.save(payment);
        }
        return null;
    }

    @Override
    public boolean delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public List<Payment> getAll() {
        return repository.findAll();
    }

    @Override
    public List<Payment> findByBooking(Booking booking) {
        return List.of();
    }

    @Override
    public List<Payment> findByStatus(Payment.PaymentStatus status) {
        return List.of();
    }
}
