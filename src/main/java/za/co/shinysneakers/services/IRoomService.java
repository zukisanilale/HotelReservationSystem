package za.co.shinysneakers.services;

import za.co.shinysneakers.domain.Room;
import za.co.shinysneakers.domain.Room.RoomStatus;
import java.util.List;

public interface IRoomService {

    Room create(Room room);

    Room read(Long roomId);

    Room update(Room room);

    boolean delete(Long roomId);

    List<Room> getAll();

    List<Room> findByStatus(RoomStatus status);
}
