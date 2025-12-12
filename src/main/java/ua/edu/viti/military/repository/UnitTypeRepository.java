package ua.edu.viti.military.repository;

import ua.edu.viti.military.model.entity.UnitType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for UnitType entity.
 */
@Repository
public interface UnitTypeRepository extends JpaRepository<UnitType, Long> {
    Optional<UnitType> findByCode(String code);

    Optional<UnitType> findByNameIgnoreCase(String name);

    List<UnitType> findByNameContainingIgnoreCase(String name);
}
