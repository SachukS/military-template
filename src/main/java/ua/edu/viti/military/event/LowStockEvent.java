package ua.edu.viti.military.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class LowStockEvent extends ApplicationEvent {

    private final Long itemId;
    private final String itemName;
    private final Integer currentQuantity;
    private final Integer minimumStock;

    public LowStockEvent(Object source, Long itemId, String itemName,
                         Integer currentQuantity, Integer minimumStock) {
        super(source);
        this.itemId = itemId;
        this.itemName = itemName;
        this.currentQuantity = currentQuantity;
        this.minimumStock = minimumStock;
    }
}