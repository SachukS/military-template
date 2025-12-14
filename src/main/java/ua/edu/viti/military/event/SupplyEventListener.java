package ua.edu.viti.military.event;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@Slf4j
public class SupplyEventListener {
    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleItemIssued(ItemIssuedEvent event) {
        log.info("EVENT: Майно видано: {}, Кількість: {} (Time: {})", 
            event.getItemName(), event.getQuantity(), event.getTimestamp());
        // Тут можна додати відправку email або сповіщення
    }
}
