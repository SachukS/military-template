package ua.edu.viti.military.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import ua.edu.viti.military.service.MetricsService;

@Component
@RequiredArgsConstructor
@Slf4j
public class MovementEventListener {

    private final MetricsService metricsService;

    @EventListener
    @Async
    public void handleMovement(MovementEvent event) {
        log.info("Handling movement event: {} {}", event.getEntityType(), event.getEntityId());
        // Example: record metric
        metricsService.recordItemIssued(event.getEntityType(), event.getQuantity());
    }
}
