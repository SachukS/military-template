package ua.edu.viti.military.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.request.MovementRequestDTO;
import ua.edu.viti.military.dto.response.MovementResponseDTO;
import ua.edu.viti.military.entity.MovementLog;
import ua.edu.viti.military.event.ItemIssuedEvent;
import ua.edu.viti.military.event.ItemReturnedEvent;
import ua.edu.viti.military.event.LowStockEvent;
import ua.edu.viti.military.repository.MovementLogRepository;
import ua.edu.viti.military.service.MetricsService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class MovementService {

    private final MovementLogRepository movementLogRepository;
    private final ApplicationEventPublisher eventPublisher;
    private final MetricsService metricsService;

    @Transactional
    public MovementResponseDTO logOperation(MovementRequestDTO dto, String performedBy) {
        log.info("Logging operation: {} on {}#{} by {}",
                dto.getOperation(), dto.getEntityType(), dto.getEntityId(), performedBy);

        MovementLog logEntity = new MovementLog();
        logEntity.setEntityId(dto.getEntityId());
        logEntity.setEntityType(dto.getEntityType());
        logEntity.setOperation(dto.getOperation());
        logEntity.setChanges(dto.getChanges());
        logEntity.setPerformedBy(performedBy == null ? "system" : performedBy);

        MovementLog saved = movementLogRepository.save(logEntity);

        // publish events for common operations
        String op = dto.getOperation() != null ? dto.getOperation().toUpperCase() : "";
        try {
            if (op.equals("ISSUE")) {
                Integer qty = null;
                try { qty = Integer.valueOf(dto.getChanges() == null ? "0" : dto.getChanges()); } catch (Exception ignored) {}
                eventPublisher.publishEvent(new ItemIssuedEvent(this, dto.getEntityType(), dto.getEntityId(), qty, performedBy));
                metricsService.recordItemIssued(dto.getEntityType(), qty);
            } else if (op.equals("RETURN")) {
                Integer qty = null;
                try { qty = Integer.valueOf(dto.getChanges() == null ? "0" : dto.getChanges()); } catch (Exception ignored) {}
                eventPublisher.publishEvent(new ItemReturnedEvent(this, dto.getEntityType(), dto.getEntityId(), qty, performedBy));
                metricsService.recordItemReturned(qty);
            }
            // Low stock check example (placeholder)
            // if (currentQuantity < minimum) eventPublisher.publishEvent(new LowStockEvent(this, ...));
        } catch (Exception e) {
            log.error("Error publishing event: {}", e.getMessage());
        }

        MovementResponseDTO resp = new MovementResponseDTO();
        resp.setId(saved.getId());
        resp.setEntityId(saved.getEntityId());
        resp.setEntityType(saved.getEntityType());
        resp.setOperation(saved.getOperation());
        resp.setChanges(saved.getChanges());
        resp.setPerformedBy(saved.getPerformedBy());
        resp.setPerformedAt(saved.getPerformedAt());

        return resp;
    }

    public List<MovementResponseDTO> getHistory(String entityType, Long entityId) {
        return movementLogRepository.findByEntityTypeAndEntityIdOrderByPerformedAtDesc(entityType, entityId)
                .stream()
                .map(m -> {
                    MovementResponseDTO dto = new MovementResponseDTO();
                    dto.setId(m.getId());
                    dto.setEntityId(m.getEntityId());
                    dto.setEntityType(m.getEntityType());
                    dto.setOperation(m.getOperation());
                    dto.setChanges(m.getChanges());
                    dto.setPerformedBy(m.getPerformedBy());
                    dto.setPerformedAt(m.getPerformedAt());
                    return dto;
                }).toList();
    }
}
