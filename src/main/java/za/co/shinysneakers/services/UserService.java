package za.co.shinysneakers.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.co.shinysneakers.domain.User;
import za.co.shinysneakers.repositories.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements IUserService {

    private final UserRepository repository;

    @Autowired
    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public User create(User user) {
        return repository.save(user);
    }

    @Override
    public User read(Long userId) {
        return repository.findById(userId).orElse(null);
    }

    @Override
    public User update(User user) {
        if (repository.existsById(user.getId())) {
            return repository.save(user);
        }
        return null;
    }

    @Override
    public boolean delete(Long userId) {
        if (repository.existsById(userId)) {
            repository.deleteById(userId);
            return true;
        }
        return false;
    }

    @Override
    public List<User> getAll() {
        return repository.findAll();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return repository.findByEmailIgnoreCase(email);
    }

    @Override
    public User deactivate(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public User reactivate(Long id) {
        return repository.findById(id).orElse(null);
    }
}
