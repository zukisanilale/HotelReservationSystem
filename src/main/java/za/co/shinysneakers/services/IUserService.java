package za.co.shinysneakers.services;

import za.co.shinysneakers.domain.User;
import java.util.List;
import java.util.Optional;

public interface IUserService {

    User create(User user);

    User read(Long userId);

    User update(User user);

    boolean delete(Long userId);

    List<User> getAll();

    Optional<User> findByEmail(String email);

    User deactivate(Long id);

    User reactivate(Long id);
}
