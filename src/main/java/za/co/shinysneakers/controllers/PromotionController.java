package za.co.shinysneakers.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.co.shinysneakers.domain.Promotion;
import za.co.shinysneakers.services.IPromotionService;

import java.util.List;

@RestController
@RequestMapping("/api/promotions")
@CrossOrigin(origins = "http://localhost:3000")
public class PromotionController {

    private final IPromotionService service;

    @Autowired
    public PromotionController(IPromotionService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<Promotion> create(@RequestBody Promotion promotion) {
        return ResponseEntity.ok(service.create(promotion));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Promotion> read(@PathVariable Long id) {
        Promotion promotion = service.read(id);
        if (promotion != null) return ResponseEntity.ok(promotion);
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/update")
    public ResponseEntity<Promotion> update(@RequestBody Promotion promotion) {
        Promotion updated = service.update(promotion);
        if (updated != null) return ResponseEntity.ok(updated);
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.delete(id)) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/all")
    public ResponseEntity<List<Promotion>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
}
