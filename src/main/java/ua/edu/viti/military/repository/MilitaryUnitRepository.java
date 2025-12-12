package ua.edu.viti.military.repository;

import ua.edu.viti.military.model.entity.MilitaryUnit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for MilitaryUnit entity.
 */
@Repository
public interface MilitaryUnitRepository extends JpaRepository<MilitaryUnit, Long> {
    Optional<MilitaryUnit> findByCode(String code);

    Optional<MilitaryUnit> findByNameIgnoreCase(String name);

    List<MilitaryUnit> findByUnitTypeId(Long unitTypeId);

    List<MilitaryUnit> findByNameContainingIgnoreCase(String name);

    List<MilitaryUnit> searchByName(String keyword);
}
