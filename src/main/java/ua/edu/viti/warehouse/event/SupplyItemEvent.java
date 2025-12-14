package ua.edu.viti.warehouse.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;
import ua.edu.viti.warehouse.entity.SupplyItem;

@Getter
public class SupplyItemEvent extends ApplicationEvent {

    private final SupplyItem item;
    private final String eventType;  // CREATED, UPDATED, DELETED, EXPIRING_SOON

    public SupplyItemEvent(Object source, SupplyItem item, String eventType) {
        super(source);
        this.item = item;
        this.eventType = eventType;
    }
}
