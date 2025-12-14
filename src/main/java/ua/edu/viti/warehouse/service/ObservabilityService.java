package ua.edu.viti.warehouse.service;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.edu.viti.warehouse.entity.SupplyMovement;

@Slf4j
@Service
public class ObservabilityService {

    @Autowired
    private MeterRegistry meterRegistry;

    private static final String MOVEMENT_CREATED = "warehouse.movements.created";
    private static final String MOVEMENT_FAILED = "warehouse.movements.failed";
    private static final String ITEM_EXPIRING = "warehouse.items.expiring";

    public void logMovementCreated(SupplyMovement movement) {
        Counter.builder(MOVEMENT_CREATED)
                .description("Number of supply movements created")
                .tag("type", movement.getType().toString())
                .register(meterRegistry)
                .increment();

        log.info("Supply movement created: {\"id\": {}, \"type\": {}, \"quantity\": {}, \"item_id\": {}, \"timestamp\": \"{}\"}",
                movement.getId(),
                movement.getType(),
                movement.getQuantity(),
                movement.getItem().getId(),
                movement.getPerformedAt());
    }

    public void logMovementFailed(Exception exception) {
        Counter.builder(MOVEMENT_FAILED)
                .description("Number of failed supply movements")
                .tag("error", exception.getClass().getSimpleName())
                .register(meterRegistry)
                .increment();

        log.error("Supply movement failed: {\"error\": \"{}\", \"message\": \"{}\"}",
                exception.getClass().getSimpleName(),
                exception.getMessage());
    }

    public void logExpiringItems(long count) {
        Counter.builder(ITEM_EXPIRING)
                .description("Number of items expiring soon")
                .register(meterRegistry)
                .increment(count);

        log.warn("Expiring items detected: {\"count\": {}, \"timestamp\": \"{}\"}",
                count,
                java.time.LocalDateTime.now());
    }

    public void logStructuredEvent(String eventName, String details) {
        log.info("{}: {}", eventName, details);
    }
}
