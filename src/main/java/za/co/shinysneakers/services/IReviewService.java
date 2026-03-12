package za.co.shinysneakers.services;

import za.co.shinysneakers.domain.Review;
import za.co.shinysneakers.domain.Room;
import za.co.shinysneakers.domain.User;
import java.util.List;

public interface IReviewService {

    Review create(Review review);

    Review read(Long reviewId);

    Review update(Review review);

    boolean delete(Long reviewId);

    List<Review> getAll();

    List<Review> findByRoom(Room room);

    List<Review> findByUser(User user);
}
