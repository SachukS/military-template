package ua.edu.viti.military.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import ua.edu.viti.military.model.Assignment;
import ua.edu.viti.military.repository.AssignmentRepository;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
public class AssignmentController {

    private final AssignmentRepository assignmentRepository;

    public AssignmentController(AssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    @GetMapping
    public List<Assignment> list() {
        return assignmentRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Assignment> get(@PathVariable Long id) {
        return assignmentRepository.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Assignment> create(@Valid @RequestBody Assignment a) {
        return ResponseEntity.ok(assignmentRepository.save(a));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Assignment> update(@PathVariable Long id, @Valid @RequestBody Assignment update) {
        return assignmentRepository.findById(id).map(existing -> {
            existing.setPositionName(update.getPositionName());
            existing.setRequiredSpecialization(update.getRequiredSpecialization());
            existing.setRequiredClearance(update.getRequiredClearance());
            existing.setStartDate(update.getStartDate());
            existing.setEndDate(update.getEndDate());
            existing.setActive(update.isActive());
            return ResponseEntity.ok(assignmentRepository.save(existing));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return assignmentRepository.findById(id).map(a -> {
            assignmentRepository.delete(a);
            return ResponseEntity.noContent().build();
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/by-personnel/{personnelId}")
    public List<Assignment> byPersonnel(@PathVariable Long personnelId) {
        return assignmentRepository.findByPersonnelId(personnelId);
    }

    @GetMapping("/by-unit/{unitId}")
    public List<Assignment> byUnit(@PathVariable Long unitId) {
        return assignmentRepository.findByMilitaryUnitId(unitId);
    }
}
