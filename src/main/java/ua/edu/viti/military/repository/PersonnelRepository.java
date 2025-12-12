package ua.edu.viti.military.repository;

import ua.edu.viti.military.model.entity.Personnel;
import ua.edu.viti.military.model.enums.Rank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Personnel entity.
 */
@Repository
public interface PersonnelRepository extends JpaRepository<Personnel, Long> {
    Optional<Personnel> findByMilitaryId(String militaryId);

    List<Personnel> findByMilitaryUnitId(Long unitId);

    List<Personnel> findByRank(String rank);

    List<Personnel> findByFirstNameContainingOrLastNameContainingIgnoreCase(String firstName, String lastName);
}
