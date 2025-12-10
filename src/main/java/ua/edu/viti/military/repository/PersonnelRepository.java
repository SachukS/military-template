package ua.edu.viti.military.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.viti.military.model.Personnel;
import java.util.Optional;

public interface PersonnelRepository extends JpaRepository<Personnel, Long> {
    Optional<Personnel> findByMilitaryId(String militaryId);
}
