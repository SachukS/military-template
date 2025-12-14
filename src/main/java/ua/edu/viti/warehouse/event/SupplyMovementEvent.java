package ua.edu.viti.warehouse.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;
import ua.edu.viti.warehouse.entity.SupplyMovement;

@Getter
public class SupplyMovementEvent extends ApplicationEvent {

    private final SupplyMovement movement;
    private final String eventType;  // CREATED, UPDATED, DELETED

    public SupplyMovementEvent(Object source, SupplyMovement movement, String eventType) {
        super(source);
        this.movement = movement;
        this.eventType = eventType;
    }
}
