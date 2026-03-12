package za.co.shinysneakers.services;

import za.co.shinysneakers.domain.Booking;
import za.co.shinysneakers.domain.User;
import java.util.List;

public interface IBookingService {

    Booking create(Booking booking);

    Booking read(Long bookingId);

    Booking update(Booking booking);

    boolean delete(Long bookingId);

    List<Booking> getAll();

    List<Booking> findByUser(User user);
}
