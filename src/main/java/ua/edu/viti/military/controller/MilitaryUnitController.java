package ua.edu.viti.military.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import ua.edu.viti.military.model.MilitaryUnit;
import ua.edu.viti.military.repository.MilitaryUnitRepository;

import java.util.List;

@RestController
@RequestMapping("/api/units")
public class MilitaryUnitController {

    private final MilitaryUnitRepository unitRepository;

    public MilitaryUnitController(MilitaryUnitRepository unitRepository) {
        this.unitRepository = unitRepository;
    }

    @GetMapping
    public List<MilitaryUnit> list() {
        return unitRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MilitaryUnit> get(@PathVariable Long id) {
        return unitRepository.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MilitaryUnit> create(@Valid @RequestBody MilitaryUnit unit) {
        return ResponseEntity.ok(unitRepository.save(unit));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MilitaryUnit> update(@PathVariable Long id, @Valid @RequestBody MilitaryUnit updated) {
        return unitRepository.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setUnitType(updated.getUnitType());
            return ResponseEntity.ok(unitRepository.save(existing));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return unitRepository.findById(id).map(u -> {
            unitRepository.delete(u);
            return ResponseEntity.noContent().build();
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
