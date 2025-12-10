package ua.edu.viti.military.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import ua.edu.viti.military.model.Assignment;
import ua.edu.viti.military.model.MilitaryUnit;
import ua.edu.viti.military.model.Personnel;
import ua.edu.viti.military.repository.MilitaryUnitRepository;
import ua.edu.viti.military.repository.PersonnelRepository;
import ua.edu.viti.military.service.AssignmentService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PersonnelController {

    private final PersonnelRepository personnelRepository;
    private final MilitaryUnitRepository unitRepository;
    private final AssignmentService assignmentService;

    public PersonnelController(PersonnelRepository personnelRepository, MilitaryUnitRepository unitRepository,
            AssignmentService assignmentService) {
        this.personnelRepository = personnelRepository;
        this.unitRepository = unitRepository;
        this.assignmentService = assignmentService;
    }

    @PostMapping("/personnel")
    public ResponseEntity<Personnel> createPersonnel(@Valid @RequestBody Personnel p) {
        Personnel saved = personnelRepository.save(p);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/personnel")
    public List<Personnel> listPersonnel() {
        return personnelRepository.findAll();
    }

    @GetMapping("/personnel/{id}")
    public ResponseEntity<Personnel> getPersonnel(@PathVariable Long id) {
        return personnelRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/personnel/{id}")
    public ResponseEntity<Personnel> updatePersonnel(@PathVariable Long id, @Valid @RequestBody Personnel update) {
        return personnelRepository.findById(id).map(existing -> {
            existing.setFirstName(update.getFirstName());
            existing.setLastName(update.getLastName());
            existing.setRank(update.getRank());
            existing.setSpecialization(update.getSpecialization());
            existing.setContractEndDate(update.getContractEndDate());
            existing.setSecurityClearance(update.getSecurityClearance());
            existing.setMedicalCategory(update.getMedicalCategory());
            Personnel saved = personnelRepository.save(existing);
            return ResponseEntity.ok(saved);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/personnel/{id}")
    public ResponseEntity<?> deletePersonnel(@PathVariable Long id) {
        return personnelRepository.findById(id).map(p -> {
            personnelRepository.delete(p);
            return ResponseEntity.noContent().build();
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/assignments/assign")
    public ResponseEntity<?> assign(@RequestParam Long personnelId, @RequestParam Long unitId,
            @Valid @RequestBody Assignment assignment) {
        try {
            Assignment a = assignmentService.assign(personnelId, unitId, assignment);
            return ResponseEntity.ok(a);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}
