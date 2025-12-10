package ua.edu.viti.military.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.edu.viti.military.entity.UnitType;

import java.util.List;
import java.util.Optional;

@Repository
public interface UnitTypeRepository extends JpaRepository<UnitType, Long> {
    
    Optional<UnitType> findByCode(String code);
    
    Optional<UnitType> findByName(String name);
    
    boolean existsByCode(String code);
    
    boolean existsByName(String name);
    
    List<UnitType> findByHierarchy(Integer hierarchy);
    
    List<UnitType> findAllByOrderByHierarchyAsc();
}
