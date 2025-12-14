package ua.edu.viti.warehouse.event;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import ua.edu.viti.warehouse.service.ObservabilityService;

@Slf4j
@Component
public class SupplyEventListener {

    @Autowired
    private ObservabilityService observabilityService;

    @Async
    @EventListener
    public void handleSupplyMovementEvent(SupplyMovementEvent event) {
        try {
            log.info("Processing supply movement event: {} - {}", event.getEventType(), event.getMovement().getId());
            observabilityService.logMovementCreated(event.getMovement());
        } catch (Exception e) {
            log.error("Error processing movement event", e);
            observabilityService.logMovementFailed(e);
        }
    }

    @Async
    @EventListener
    public void handleSupplyItemEvent(SupplyItemEvent event) {
        try {
            log.info("Processing supply item event: {} - {}", event.getEventType(), event.getItem().getId());

            if ("EXPIRING_SOON".equals(event.getEventType())) {
                observabilityService.logExpiringItems(1);
            }

            observabilityService.logStructuredEvent(
                    "SUPPLY_ITEM_" + event.getEventType(),
                    String.format("{\"item_id\": %d, \"name\": \"%s\", \"status\": \"%s\"}",
                            event.getItem().getId(),
                            event.getItem().getName(),
                            event.getItem().getStatus())
            );
        } catch (Exception e) {
            log.error("Error processing item event", e);
        }
    }
}
