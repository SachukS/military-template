package ua.edu.viti.military.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.time.LocalDateTime;

@Getter
public class ItemReturnedEvent extends ApplicationEvent {

    private final Long itemId;
    private final String itemName;
    private final Integer quantity;
    private final String performedBy;
    private final LocalDateTime eventTime; // 👈 інша назва

    public ItemReturnedEvent(Object source, Long itemId, String itemName,
                             Integer quantity, String performedBy) {
        super(source);
        this.itemId = itemId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.performedBy = performedBy;
        this.eventTime = LocalDateTime.now();
    }
}
