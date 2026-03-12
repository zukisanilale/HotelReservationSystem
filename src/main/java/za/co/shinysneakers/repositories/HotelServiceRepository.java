package za.co.shinysneakers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import za.co.shinysneakers.domain.Service;

public interface HotelServiceRepository extends JpaRepository<Service, Long> {
}
