package ua.edu.viti.military.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ua.edu.viti.military.entity.MilitaryUnit;
import ua.edu.viti.military.entity.Personnel;
import ua.edu.viti.military.entity.Rank;
import ua.edu.viti.military.entity.SecurityClearance;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PersonnelRepository extends JpaRepository<Personnel, Long> {
    
    Optional<Personnel> findByMilitaryId(String militaryId);
    
    boolean existsByMilitaryId(String militaryId);
    
    boolean existsByEmail(String email);
    
    List<Personnel> findByRank(Rank rank);
    
    List<Personnel> findByUnit(MilitaryUnit unit);
    
    List<Personnel> findByUnitId(Long unitId);
    
    List<Personnel> findBySecurityClearance(SecurityClearance securityClearance);
    
    List<Personnel> findByLastNameContainingIgnoreCase(String lastName);
    
    @Query("SELECT p FROM Personnel p WHERE p.contractEndDate <= :date")
    List<Personnel> findByContractEndDateBefore(@Param("date") LocalDate date);
    
    @Query("SELECT p FROM Personnel p WHERE p.contractEndDate BETWEEN :startDate AND :endDate")
    List<Personnel> findByContractEndingBetween(
            @Param("startDate") LocalDate startDate, 
            @Param("endDate") LocalDate endDate);
    
    @Query("SELECT p FROM Personnel p WHERE p.unit IS NULL")
    List<Personnel> findUnassignedPersonnel();
    
    List<Personnel> findBySpecializationContainingIgnoreCase(String specialization);
}
