package za.co.shinysneakers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import za.co.shinysneakers.domain.Room;
import za.co.shinysneakers.domain.Room.RoomStatus;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByStatus(RoomStatus status);
}
