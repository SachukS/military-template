package ua.edu.viti.military.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ua.edu.viti.military.entity.MovementLog;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MovementLogRepository extends JpaRepository<MovementLog, Long> {
    
    List<MovementLog> findByPersonnelId(Long personnelId);
    
    List<MovementLog> findByOperationType(String operationType);
    
    @Query("SELECT m FROM MovementLog m WHERE m.personnel.id = :personnelId ORDER BY m.operationDate DESC")
    List<MovementLog> findMovementHistoryForPersonnel(@Param("personnelId") Long personnelId);
    
    @Query("SELECT m FROM MovementLog m WHERE m.operationDate BETWEEN :startDate AND :endDate ORDER BY m.operationDate DESC")
    List<MovementLog> findMovementsByDateRange(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );
}
