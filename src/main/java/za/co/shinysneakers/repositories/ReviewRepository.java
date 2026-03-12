package za.co.shinysneakers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import za.co.shinysneakers.domain.Review;
import za.co.shinysneakers.domain.User;
import za.co.shinysneakers.domain.Room;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByRoom(Room room);
    List<Review> findByUser(User user);
}
