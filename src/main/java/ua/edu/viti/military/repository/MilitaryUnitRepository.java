package ua.edu.viti.military.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ua.edu.viti.military.entity.MilitaryUnit;
import ua.edu.viti.military.entity.UnitType;

import java.util.List;
import java.util.Optional;

@Repository
public interface MilitaryUnitRepository extends JpaRepository<MilitaryUnit, Long> {
    
    Optional<MilitaryUnit> findByCode(String code);
    
    boolean existsByCode(String code);
    
    List<MilitaryUnit> findByUnitType(UnitType unitType);
    
    List<MilitaryUnit> findByUnitTypeId(Long unitTypeId);
    
    List<MilitaryUnit> findByParentUnit(MilitaryUnit parentUnit);
    
    List<MilitaryUnit> findByParentUnitId(Long parentUnitId);
    
    List<MilitaryUnit> findByParentUnitIsNull(); // кореневі підрозділи
    
    @Query("SELECT mu FROM MilitaryUnit mu WHERE mu.currentStrength < mu.strength")
    List<MilitaryUnit> findUnitsNotFullyStaffed();
    
    @Query("SELECT mu FROM MilitaryUnit mu WHERE mu.location LIKE %:location%")
    List<MilitaryUnit> findByLocationContaining(@Param("location") String location);
    
    List<MilitaryUnit> findByCommanderId(Long commanderId);
}
