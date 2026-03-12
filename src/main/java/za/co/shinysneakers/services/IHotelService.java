package za.co.shinysneakers.services;

import za.co.shinysneakers.domain.Service;
import java.util.List;

public interface IHotelService {

    Service create(Service service);

    Service read(Long serviceId);

    Service update(Service service);

    boolean delete(Long serviceId);

    List<Service> getAll();
}
