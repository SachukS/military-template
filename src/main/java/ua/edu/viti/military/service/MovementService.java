package ua.edu.viti.military.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.request.MovementRequestDTO;
import ua.edu.viti.military.dto.response.MovementResponseDTO;
import ua.edu.viti.military.entity.MovementLog;
import ua.edu.viti.military.entity.MovementType;
import ua.edu.viti.military.event.MovementEvent;
import ua.edu.viti.military.repository.MovementLogRepository;
import ua.edu.viti.military.mapper.MovementMapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class MovementService {

    private final MovementLogRepository movementRepository;
    private final ApplicationEventPublisher eventPublisher;
    private final MetricsService metricsService;
    private final MovementMapper movementMapper;
    private static final Logger log = LoggerFactory.getLogger(MovementService.class);

    public MovementService(MovementLogRepository movementRepository,
                           ApplicationEventPublisher eventPublisher,
                           MetricsService metricsService,
                           MovementMapper movementMapper) {
        this.movementRepository = movementRepository;
        this.eventPublisher = eventPublisher;
        this.metricsService = metricsService;
        this.movementMapper = movementMapper;
    }

    @Transactional
    public MovementResponseDTO recordMovement(MovementRequestDTO dto, String performedBy) {
        log.info("Recording movement: {} {} {}", dto.getEntityType(), dto.getEntityId(), dto.getType());

        MovementLog m = new MovementLog();
        m.setEntityType(dto.getEntityType());
        m.setEntityId(dto.getEntityId());
        m.setOperationType(dto.getType() == null ? MovementType.ISSUE : dto.getType());
        m.setQuantity(dto.getQuantity());
        m.setNotes(dto.getNotes());
        m.setPerformedBy(performedBy != null ? performedBy : "system");
        m.setPerformedAt(LocalDateTime.now());

        MovementLog saved = movementRepository.save(m);

        // Publish event and metrics
        eventPublisher.publishEvent(new MovementEvent(this, saved.getEntityType(), saved.getEntityId(), saved.getQuantity(), saved.getPerformedBy()));
        metricsService.recordItemIssued(saved.getEntityType(), saved.getQuantity());

        return movementMapper.toResponseDTO(saved);
    }

    public List<MovementResponseDTO> getHistory(String entityType, Long entityId) {
        return movementRepository.findByEntityTypeAndEntityIdOrderByPerformedAtDesc(entityType, entityId)
            .stream().map(movementMapper::toResponseDTO).collect(Collectors.toList());
    }

    public List<MovementResponseDTO> getByType(MovementType type) {
        return movementRepository.findByOperationType(type).stream().map(movementMapper::toResponseDTO).collect(Collectors.toList());
    }
    
}
