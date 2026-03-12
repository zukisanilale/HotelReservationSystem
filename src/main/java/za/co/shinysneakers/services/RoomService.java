package za.co.shinysneakers.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.co.shinysneakers.domain.Room;
import za.co.shinysneakers.domain.Room.RoomStatus;
import za.co.shinysneakers.repositories.RoomRepository;

import java.util.List;

@Service
public class RoomService implements IRoomService {

    private final RoomRepository repository;

    @Autowired
    public RoomService(RoomRepository repository) {
        this.repository = repository;
    }

    @Override
    public Room create(Room room) {
        return repository.save(room);
    }

    @Override
    public Room read(Long roomId) {
        return repository.findById(roomId).orElse(null);
    }

    @Override
    public Room update(Room room) {
        if (repository.existsById(room.getId())) {
            return repository.save(room);
        }
        return null;
    }

    @Override
    public boolean delete(Long roomId) {
        if (repository.existsById(roomId)) {
            repository.deleteById(roomId);
            return true;
        }
        return false;
    }

    @Override
    public List<Room> getAll() {
        return repository.findAll();
    }

    @Override
    public List<Room> findByStatus(RoomStatus status) {
        return repository.findByStatus(status);
    }
}
