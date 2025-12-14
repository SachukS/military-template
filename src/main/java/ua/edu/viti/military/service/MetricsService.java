package ua.edu.viti.military.service;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class MetricsService {

    private final MeterRegistry meterRegistry;

    // Counters - лічильники подій
    private final Counter itemsIssuedCounter;
    private final Counter itemsReturnedCounter;
    private final Counter lowStockAlertsCounter;

    // Timers - вимірювання тривалості
    private final Timer issueOperationTimer;

    public MetricsService(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;

        // Ініціалізація metrics
        this.itemsIssuedCounter = Counter.builder("warehouse.items.issued")
                .description("Total number of items issued")
                .tag("type", "supply")
                .register(meterRegistry);

        this.itemsReturnedCounter = Counter.builder("warehouse.items.returned")
                .description("Total number of items returned")
                .tag("type", "supply")
                .register(meterRegistry);

        this.lowStockAlertsCounter = Counter.builder("warehouse.alerts.low_stock")
                .description("Number of low stock alerts triggered")
                .tag("severity", "warning")
                .register(meterRegistry);

        this.issueOperationTimer = Timer.builder("warehouse.operations.issue.duration")
                .description("Time taken to issue items")
                .tag("operation", "issue")
                .register(meterRegistry);
    }

    /**
     * Зафіксувати видачу матеріалів
     */
    public void recordItemIssued(String itemName, Integer quantity) {
        itemsIssuedCounter.increment(quantity);

        // Додатковий gauge для кількості
        meterRegistry.gauge("warehouse.items.last_issued_quantity", quantity);

        log.debug("Metric recorded: items issued - {}, quantity - {}", itemName, quantity);
    }

    /**
     * Зафіксувати повернення
     */
    public void recordItemReturned(Integer quantity) {
        itemsReturnedCounter.increment(quantity);
    }

    /**
     * Зафіксувати сповіщення про низький запас
     */
    public void recordLowStockAlert(String itemName) {
        lowStockAlertsCounter.increment();

        log.warn("Low stock alert metric incremented for: {}", itemName);
    }

    /**
     * Виміряти тривалість операції
     */
    public <T> T measureIssueOperation(java.util.function.Supplier<T> operation) {
        return issueOperationTimer.record(operation);
    }

    /**
     * Виміряти з явним таймером
     */
    public Timer.Sample startTimer() {
        return Timer.start(meterRegistry);
    }

    public void stopTimer(Timer.Sample sample, String timerName) {
        sample.stop(Timer.builder(timerName)
                .register(meterRegistry));
    }
}