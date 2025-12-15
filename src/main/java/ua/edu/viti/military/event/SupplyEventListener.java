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
public class SupplyEventListener {

    private final MetricsService metricsService;

    @EventListener
    @Async
    public void handleItemIssued(ItemIssuedEvent event) {
        log.info("Handling ItemIssuedEvent: {} #{}, qty={}, by={}", event.getEntityType(), event.getEntityId(), event.getQuantity(), event.getPerformedBy());
        metricsService.recordItemIssued(event.getEntityType(), event.getQuantity());
        // additional async tasks: notifications, stats, etc.
    }

    @EventListener
    @Async
    public void handleItemReturned(ItemReturnedEvent event) {
        log.info("Handling ItemReturnedEvent: {} #{}, qty={}, by={}", event.getEntityType(), event.getEntityId(), event.getQuantity(), event.getPerformedBy());
        metricsService.recordItemReturned(event.getQuantity());
    }

    @EventListener
    public void handleLowStock(LowStockEvent event) {
        log.warn("Low stock detected for {} #{}: {}/{}", event.getEntityType(), event.getEntityId(), event.getCurrentQuantity(), event.getMinimumStock());
        metricsService.recordLowStockAlert(event.getEntityType());
        // could send critical alert
    }
}
