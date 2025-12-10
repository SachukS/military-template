package ua.edu.viti.military.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.viti.military.model.MilitaryUnit;

public interface MilitaryUnitRepository extends JpaRepository<MilitaryUnit, Long> {
}
