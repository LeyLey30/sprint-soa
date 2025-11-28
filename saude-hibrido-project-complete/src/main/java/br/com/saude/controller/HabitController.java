package br.com.saude.controller;

import br.com.saude.model.Habit;
import br.com.saude.service.HabitService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/habits")
public class HabitController {
    private final HabitService service;
    public HabitController(HabitService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Habit> create(@Valid @RequestBody Habit h) {
        Habit created = service.create(h);
        return ResponseEntity.created(URI.create("/api/habits/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Habit> get(@PathVariable Long id) {
        return service.find(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Habit>> byOwner(@PathVariable Long ownerId) {
        return ResponseEntity.ok(service.findByOwner(ownerId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
