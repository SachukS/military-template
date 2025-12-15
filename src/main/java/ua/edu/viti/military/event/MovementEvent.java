package ua.edu.viti.military.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.time.LocalDateTime;

@Getter
public class MovementEvent extends ApplicationEvent {
    private final Long entityId;
    private final String entityType;
    private final Integer quantity;
    private final String performedBy;
    private final LocalDateTime occurredAt;

    public MovementEvent(Object source, String entityType, Long entityId, Integer quantity, String performedBy) {
        super(source);
        this.entityId = entityId;
        this.entityType = entityType;
        this.quantity = quantity;
        this.performedBy = performedBy;
        this.occurredAt = LocalDateTime.now();
    }
}
