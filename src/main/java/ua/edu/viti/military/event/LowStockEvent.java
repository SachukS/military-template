package ua.edu.viti.military.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class LowStockEvent extends ApplicationEvent {
    private final Long entityId;
    private final String entityType;
    private final Integer currentQuantity;
    private final Integer minimumStock;

    public LowStockEvent(Object source, String entityType, Long entityId, Integer currentQuantity, Integer minimumStock) {
        super(source);
        this.entityId = entityId;
        this.entityType = entityType;
        this.currentQuantity = currentQuantity;
        this.minimumStock = minimumStock;
    }
}
