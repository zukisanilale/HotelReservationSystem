package za.co.shinysneakers.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.co.shinysneakers.domain.Service;
import za.co.shinysneakers.services.IHotelService;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@CrossOrigin(origins = "http://localhost:3000")
public class ServiceController {

    private final IHotelService service;

    @Autowired
    public ServiceController(IHotelService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<Service> create(@RequestBody Service hotelService) {
        return ResponseEntity.ok(service.create(hotelService));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Service> read(@PathVariable Long id) {
        Service s = service.read(id);
        if (s != null) return ResponseEntity.ok(s);
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/update")
    public ResponseEntity<Service> update(@RequestBody Service hotelService) {
        Service updated = service.update(hotelService);
        if (updated != null) return ResponseEntity.ok(updated);
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.delete(id)) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/all")
    public ResponseEntity<List<Service>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
}
