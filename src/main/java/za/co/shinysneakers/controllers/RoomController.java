package za.co.shinysneakers.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.co.shinysneakers.domain.Room;
import za.co.shinysneakers.domain.Room.RoomStatus;
import za.co.shinysneakers.services.IRoomService;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin(origins = "http://localhost:3000")
public class RoomController {

    private final IRoomService service;

    @Autowired
    public RoomController(IRoomService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<Room> create(@RequestBody Room room) {
        return ResponseEntity.ok(service.create(room));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Room> read(@PathVariable Long id) {
        Room room = service.read(id);
        if (room != null) return ResponseEntity.ok(room);
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/update")
    public ResponseEntity<Room> update(@RequestBody Room room) {
        Room updated = service.update(room);
        if (updated != null) return ResponseEntity.ok(updated);
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.delete(id)) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/all")
    public ResponseEntity<List<Room>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Room>> findByStatus(@PathVariable RoomStatus status) {
        return ResponseEntity.ok(service.findByStatus(status));
    }
}
