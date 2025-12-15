package ua.edu.viti.military.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.edu.viti.military.entity.Personnel;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface PersonnelRepository extends JpaRepository<Personnel, Long> {
    boolean existsByMilitaryId(String militaryId);
    List<Personnel> findByContractEndDateBefore(LocalDate date);
}