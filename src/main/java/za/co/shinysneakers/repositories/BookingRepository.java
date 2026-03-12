package za.co.shinysneakers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import za.co.shinysneakers.domain.Booking;
import za.co.shinysneakers.domain.User;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUser(User user);
}
