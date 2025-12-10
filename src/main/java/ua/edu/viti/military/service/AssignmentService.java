package ua.edu.viti.military.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.model.Assignment;
import ua.edu.viti.military.model.MilitaryUnit;
import ua.edu.viti.military.model.Personnel;
import ua.edu.viti.military.repository.AssignmentRepository;
import ua.edu.viti.military.repository.MilitaryUnitRepository;
import ua.edu.viti.military.repository.PersonnelRepository;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final PersonnelRepository personnelRepository;
    private final MilitaryUnitRepository unitRepository;

    public AssignmentService(AssignmentRepository assignmentRepository, PersonnelRepository personnelRepository, MilitaryUnitRepository unitRepository) {
        this.assignmentRepository = assignmentRepository;
        this.personnelRepository = personnelRepository;
        this.unitRepository = unitRepository;
    }

    @Transactional
    public Assignment assign(Long personnelId, Long unitId, Assignment assignment) {
        Personnel p = personnelRepository.findById(personnelId).orElseThrow(() -> new IllegalArgumentException("Personnel not found"));
        MilitaryUnit u = unitRepository.findById(unitId).orElseThrow(() -> new IllegalArgumentException("Unit not found"));

        // Business rules
        if (assignment.getRequiredSpecialization() != null && !assignment.getRequiredSpecialization().equals(p.getSpecialization())) {
            throw new IllegalArgumentException("Personnel specialization does not match required specialization");
        }

        LocalDate start = assignment.getStartDate() != null ? assignment.getStartDate() : LocalDate.now();
        if (p.getContractEndDate() != null && !p.getContractEndDate().isAfter(start)) {
            throw new IllegalArgumentException("Cannot assign: contract is expired or ends on/ before start date");
        }

        if (assignment.getRequiredClearance() != null && !p.getSecurityClearance().meetsRequirement(assignment.getRequiredClearance())) {
            throw new IllegalArgumentException("Personnel clearance insufficient for this position");
        }

        assignment.setPersonnel(p);
        assignment.setMilitaryUnit(u);
        assignment.setActive(true);

        p.addAssignment(assignment);
        u.addAssignment(assignment);

        return assignmentRepository.save(assignment);
    }

    public List<Personnel> findContractsEndingWithinDays(int days) {
        LocalDate now = LocalDate.now();
        LocalDate threshold = now.plusDays(days);
        return personnelRepository.findAll().stream()
                .filter(p -> p.getContractEndDate() != null && !p.getContractEndDate().isBefore(now) && !p.getContractEndDate().isAfter(threshold))
                .toList();
    }
}
