package ua.edu.viti.military.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;
import ua.edu.viti.military.entity.SupplyItems;

import java.time.LocalDateTime;

@Getter
public class ItemIssuedEvent extends ApplicationEvent {

    private final Long itemId;
    private final String itemName;
    private final Integer quantity;
    private final String recipientName;
    private final String performedBy;
    private final LocalDateTime  issuedAt;

    public ItemIssuedEvent(Object source, SupplyItems item, Integer quantity,
                           String recipientName, String performedBy) {
        super(source);
        this.itemId = item.getId();
        this.itemName = item.getName();
        this.quantity = quantity;
        this.recipientName = recipientName;
        this.performedBy = performedBy;
        this.issuedAt = LocalDateTime.now();
    }
}