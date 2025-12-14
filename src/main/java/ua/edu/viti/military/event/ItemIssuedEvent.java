package ua.edu.viti.military.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;
import java.time.LocalDateTime;

@Getter
public class ItemIssuedEvent extends ApplicationEvent {
    private final String itemName;
    private final Integer quantity;
    private final LocalDateTime issuedAt; // Виправлено: змінили ім'я поля

    public ItemIssuedEvent(Object source, String itemName, Integer quantity) {
        super(source);
        this.itemName = itemName;
        this.quantity = quantity;
        this.issuedAt = LocalDateTime.now();
    }
}
