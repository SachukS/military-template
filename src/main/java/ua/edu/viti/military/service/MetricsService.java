package ua.edu.viti.military.service;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MetricsService {

    private final MeterRegistry meterRegistry;
    private final Counter itemsIssuedCounter;
    private final Counter itemsReturnedCounter;
    private final Counter lowStockAlertsCounter;
    private final Timer issueOperationTimer;

    public MetricsService(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
        this.itemsIssuedCounter = Counter.builder("warehouse.items.issued").description("Total number of items issued").tag("type","supply").register(meterRegistry);
        this.itemsReturnedCounter = Counter.builder("warehouse.items.returned").description("Total number of items returned").tag("type","supply").register(meterRegistry);
        this.lowStockAlertsCounter = Counter.builder("warehouse.alerts.low_stock").description("Number of low stock alerts triggered").tag("severity","warning").register(meterRegistry);
        this.issueOperationTimer = Timer.builder("warehouse.operations.issue.duration").description("Time taken to issue items").tag("operation","issue").register(meterRegistry);
    }

    public void recordItemIssued(String itemName, Integer quantity) {
        itemsIssuedCounter.increment(quantity == null ? 1 : quantity);
        meterRegistry.gauge("warehouse.items.last_issued_quantity", quantity == null ? 0 : quantity);
        log.debug("Metric recorded: items issued - {}, quantity - {}", itemName, quantity);
    }

    public void recordItemReturned(Integer quantity) {
        itemsReturnedCounter.increment(quantity == null ? 1 : quantity);
    }

    public void recordLowStockAlert(String itemName) {
        lowStockAlertsCounter.increment();
        log.warn("Low stock alert metric incremented for: {}", itemName);
    }

    public <T> T measureIssueOperation(java.util.function.Supplier<T> operation) {
        return issueOperationTimer.record(operation);
    }
}
