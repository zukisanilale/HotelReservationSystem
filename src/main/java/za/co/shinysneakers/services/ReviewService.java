package za.co.shinysneakers.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.co.shinysneakers.domain.Review;
import za.co.shinysneakers.domain.Room;
import za.co.shinysneakers.domain.User;
import za.co.shinysneakers.repositories.ReviewRepository;

import java.util.List;

@Service
public class ReviewService implements IReviewService {

    private final ReviewRepository repository;

    @Autowired
    public ReviewService(ReviewRepository repository) {
        this.repository = repository;
    }

    @Override
    public Review create(Review review) {
        return repository.save(review);
    }

    @Override
    public Review read(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Review update(Review review) {
        if (repository.existsById(review.getId())) {
            return repository.save(review);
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
    public List<Review> getAll() {
        return repository.findAll();
    }

    @Override
    public List<Review> findByRoom(Room room) {
        return List.of();
    }

    @Override
    public List<Review> findByUser(User user) {
        return List.of();
    }
}
