package ua.edu.viti.military.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.edu.viti.military.entity.MovementLog;

import java.util.List;

@Repository
public interface MovementLogRepository extends JpaRepository<MovementLog, Long> {
    List<MovementLog> findByEntityTypeAndEntityIdOrderByPerformedAtDesc(String entityType, Long entityId);
}
