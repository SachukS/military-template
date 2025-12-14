package ua.edu.viti.military.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.transaction.event.TransactionPhase;

/**
 * Listener для обробки подій переміщення персоналу
 * Асинхронна обробка для уникнення блокування основного потоку
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class PersonnelMovementListener {
    
    @EventListener
    @Async
    public void onPersonnelMoved(PersonnelMovedEvent event) {
        try {
            log.info("Personnel moved: {} {} from {} to {} by {}", 
                event.getPersonnel().getFirstName(),
                event.getPersonnel().getLastName(),
                event.getFromUnit() != null ? event.getFromUnit().getName() : "INITIAL",
                event.getToUnit().getName(),
                event.getPerformedBy()
            );
            
            // Можна додати додаткову логіку:
            // - Відправка повідомлень
            // - Оновлення кеша
            // - Запис в зовнішню систему
            
        } catch (Exception e) {
            log.error("Error processing personnel movement event", e);
        }
    }
    
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Async
    public void onPersonnelMovedAfterCommit(PersonnelMovedEvent event) {
        try {
            log.info("Personnel movement committed: {}", event.getPersonnel().getId());
            // Операції, які мають виконатись тільки після успішного фіксування в БД
            
        } catch (Exception e) {
            log.error("Error in post-commit personnel movement handler", e);
        }
    }
}
