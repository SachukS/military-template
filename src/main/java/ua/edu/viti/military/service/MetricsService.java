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
    private final Counter lowStockCounter;
    private final Timer issueTimer;

    public MetricsService(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
        this.itemsIssuedCounter = Counter.builder("warehouse.items.issued").description("Total items issued").register(meterRegistry);
        this.itemsReturnedCounter = Counter.builder("warehouse.items.returned").description("Total items returned").register(meterRegistry);
        this.lowStockCounter = Counter.builder("warehouse.lowstock.alerts").description("Low stock alerts").register(meterRegistry);
        this.issueTimer = Timer.builder("warehouse.operations.issue.duration").description("Issue operation duration").register(meterRegistry);
    }

    public void recordItemIssued(String entityType, Integer quantity) {
        if (quantity != null) itemsIssuedCounter.increment(quantity);
        log.debug("Metric recorded: issued {} x{}", entityType, quantity);
    }

    public void recordItemReturned(Integer quantity) {
        if (quantity != null) itemsReturnedCounter.increment(quantity);
        log.debug("Metric recorded: returned x{}", quantity);
    }

    public void recordLowStockAlert(String entityType) {
        lowStockCounter.increment();
        log.warn("Low stock metric incremented for {}", entityType);
    }

    public <T> T measureIssue(java.util.function.Supplier<T> supplier) {
        return issueTimer.record(supplier::get);
    }
}
