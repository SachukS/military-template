package ua.edu.viti.military.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.entity.MovementLog;
import ua.edu.viti.military.entity.Personnel;
import ua.edu.viti.military.repository.MovementLogRepository;
import ua.edu.viti.military.repository.PersonnelRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class MovementLogService {
    
    private final MovementLogRepository movementLogRepository;
    private final PersonnelRepository personnelRepository;
    
    /**
     * Логує рух персоналу (операцію)
     */
    public MovementLog logMovement(Long personnelId, String operationType, 
                                    String description, String performedBy) {
        Personnel personnel = personnelRepository.findById(personnelId)
                .orElseThrow(() -> new RuntimeException("Personnel not found: " + personnelId));
        
        MovementLog movementLog = MovementLog.builder()
                .personnel(personnel)
                .operationType(operationType)
                .description(description)
                .performedBy(performedBy)
                .operationDate(LocalDateTime.now())
                .build();
        
        movementLog = movementLogRepository.save(movementLog);
        movementLog.getCreatedAt(); // Trigger @PrePersist
        
        log.debug("Logged movement for personnel {}: {} by {}", 
                  personnelId, operationType, performedBy);
        
        return movementLog;
    }
    
    /**
     * Логує операцію з деталями старої та нової вартості
     */
    public MovementLog logMovementWithValues(Long personnelId, String operationType,
                                             String oldValue, String newValue,
                                             String description, String performedBy) {
        Personnel personnel = personnelRepository.findById(personnelId)
                .orElseThrow(() -> new RuntimeException("Personnel not found: " + personnelId));
        
        MovementLog movementLog = MovementLog.builder()
                .personnel(personnel)
                .operationType(operationType)
                .oldValue(oldValue)
                .newValue(newValue)
                .description(description)
                .performedBy(performedBy)
                .operationDate(LocalDateTime.now())
                .build();
        
        movementLog = movementLogRepository.save(movementLog);
        
        log.info("Logged movement with value change for personnel {}: {} ({}→{})", 
                 personnelId, operationType, oldValue, newValue);
        
        return movementLog;
    }
    
    /**
     * Повертає всі рухи персоналу з пагінацією
     */
    @Transactional(readOnly = true)
    public Page<MovementLog> getMovementsByPersonnelId(Long personnelId, Pageable pageable) {
        if (!personnelRepository.existsById(personnelId)) {
            throw new RuntimeException("Personnel not found: " + personnelId);
        }
        List<MovementLog> movements = movementLogRepository.findByPersonnelId(personnelId);
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), movements.size());
        List<MovementLog> pageContent = movements.subList(start, end);
        return new PageImpl<>(pageContent, pageable, movements.size());
    }
    
    /**
     * Повертає рухи за тип операції
     */
    @Transactional(readOnly = true)
    public List<MovementLog> getMovementsByType(String operationType) {
        return movementLogRepository.findByOperationType(operationType);
    }
    
    /**
     * Повертає рухи за період часу
     */
    @Transactional(readOnly = true)
    public List<MovementLog> getMovementsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return movementLogRepository.findAll().stream()
                .filter(m -> !m.getOperationDate().isBefore(startDate) && !m.getOperationDate().isAfter(endDate))
                .collect(Collectors.toList());
    }
    
    /**
     * Аналітика: кількість операцій за тип
     */
    @Transactional(readOnly = true)
    public Map<String, Long> getMovementStats() {
        return movementLogRepository.findAll().stream()
                .collect(Collectors.groupingBy(
                        MovementLog::getOperationType,
                        Collectors.counting()
                ));
    }
    
    /**
     * Аналітика: операції за виконавцем
     */
    @Transactional(readOnly = true)
    public Map<String, Long> getMovementsByPerformer() {
        return movementLogRepository.findAll().stream()
                .collect(Collectors.groupingBy(
                        MovementLog::getPerformedBy,
                        Collectors.counting()
                ));
    }
    
    /**
     * Повертає останні 10 операцій
     */
    @Transactional(readOnly = true)
    public List<MovementLog> getRecentMovements() {
        return movementLogRepository.findAll().stream()
                .sorted((a, b) -> b.getOperationDate().compareTo(a.getOperationDate()))
                .limit(10)
                .collect(Collectors.toList());
    }
}
