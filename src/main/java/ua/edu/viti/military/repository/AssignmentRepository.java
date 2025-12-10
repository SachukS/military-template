package ua.edu.viti.military.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.viti.military.model.Assignment;
import java.time.LocalDate;
import java.util.List;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    List<Assignment> findByActiveTrue();
    List<Assignment> findByStartDateBeforeAndActiveTrue(LocalDate date);
    List<Assignment> findByPersonnelId(Long personnelId);
    List<Assignment> findByMilitaryUnitId(Long unitId);
}
