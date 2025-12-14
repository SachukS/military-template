package ua.edu.viti.military.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import ua.edu.viti.military.entity.SupplyItems;
import ua.edu.viti.military.repository.SupplyItemRepository;
import ua.edu.viti.military.service.MetricsService;

@Component
@RequiredArgsConstructor
@Slf4j
public class SupplyEventListener {

    private final SupplyItemRepository itemRepository;
    private final MetricsService metricsService;
    /**
     * Обробник видачі матеріалів
     * @TransactionalEventListener - виконується ПІСЛЯ commit транзакції
     * @Async - виконується асинхронно (не блокує основний потік)
     */
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Async
    public void handleItemIssued(ItemIssuedEvent event) {
        log.info("Processing ItemIssuedEvent: item={}, quantity={}, recipient={}",
                event.getItemName(), event.getQuantity(), event.getRecipientName());

        try {
            // 1. Надіслати email нотифікацію (імітація)
            sendEmailNotification(event);

            // 2. Оновити статистику
            updateStatistics(event);

            // 3. Перевірити низький запас
            checkLowStock(event.getItemId());

            log.info("ItemIssuedEvent processed successfully");

        } catch (Exception e) {
            log.error("Error processing ItemIssuedEvent", e);
            // В реальній системі - повторна спроба або збереження в dead letter queue
        }
    }

    /**
     * Обробник повернення матеріалів
     */
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Async
    public void handleItemReturned(ItemReturnedEvent event) {
        log.info("Processing ItemReturnedEvent: item={}, quantity={}",
                event.getItemName(), event.getQuantity());

        try {
            sendEmailNotification(event);
            updateStatistics(event);

            log.info("ItemReturnedEvent processed successfully");

        } catch (Exception e) {
            log.error("Error processing ItemReturnedEvent", e);
        }
    }

    /**
     * Обробник низького запасу
     * Синхронний - виконується одразу
     */
    @EventListener
    public void handleLowStock(LowStockEvent event) {
        log.warn("LOW STOCK ALERT: item={}, current={}, minimum={}",
                event.getItemName(), event.getCurrentQuantity(), event.getMinimumStock());

        metricsService.recordLowStockAlert(event.getItemName());
        // Відправити критичну нотифікацію
        sendCriticalAlert(event);
    }

    // Helper методи

    private void sendEmailNotification(ItemIssuedEvent event) {
        // Імітація відправки email
        log.info("Sending email notification to warehouse manager about issue: {}",
                event.getItemName());

        try {
            Thread.sleep(2000);  // Імітація затримки
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        log.info("Email sent successfully");
    }

    private void sendEmailNotification(ItemReturnedEvent event) {
        log.info("Sending email notification about return: {}", event.getItemName());

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void updateStatistics(ItemIssuedEvent event) {
        log.info("Updating statistics for issued item: {}", event.getItemName());
        // В реальній системі - збереження в окрему таблицю статистики
    }

    private void updateStatistics(ItemReturnedEvent event) {
        log.info("Updating statistics for returned item: {}", event.getItemName());
    }

    private void checkLowStock(Long itemId) {
        itemRepository.findById(itemId).ifPresent(item -> {
            // Якщо є поле minimumStock (додайте в Entity якщо потрібно)
            Integer minimumStock = 100;  // Або з БД

            if (item.getQuantity() < minimumStock) {
                // Опублікувати новий event
                log.warn("Low stock detected for item: {}", item.getName());
                // eventPublisher.publishEvent(new LowStockEvent(...));
            }
        });
    }

    private void sendCriticalAlert(LowStockEvent event) {
        log.error("CRITICAL: Sending SMS/Push notification about low stock: {}",
                event.getItemName());
    }
}