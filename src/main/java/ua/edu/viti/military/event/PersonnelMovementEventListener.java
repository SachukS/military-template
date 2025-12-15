package ua.edu.viti.military.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import ua.edu.viti.military.entity.MovementLog;
import ua.edu.viti.military.repository.MovementLogRepository;

@Component
@Slf4j
@RequiredArgsConstructor
public class PersonnelMovementEventListener {

    private final MovementLogRepository movementLogRepository;

    @EventListener
    @Async
    public void onPersonnelMovement(PersonnelMovementEvent event) {
        log.info("Processing personnel movement event: {} for personnel: {}", 
                event.getOperationType(), event.getPersonnel().getMilitaryId());

        MovementLog movementLog = MovementLog.builder()
                .personnel(event.getPersonnel())
                .operationType(event.getOperationType())
                .description(event.getDescription())
                .performedBy(event.getPerformedBy())
                .build();

        movementLogRepository.save(movementLog);
        
        log.info("Movement log saved for personnel: {}", event.getPersonnel().getMilitaryId());
    }
}
