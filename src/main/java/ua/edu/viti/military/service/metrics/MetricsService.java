package ua.edu.viti.military.service.metrics;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.function.Supplier;

/**
 * Service для збирання custom metrics
 */
@Service
@RequiredArgsConstructor
public class MetricsService {
    
    private final MeterRegistry meterRegistry;
    
    private static final String NAMESPACE = "military.app";
    
    /**
     * Інкрементує лічильник операцій з персоналом
     */
    public void incrementPersonnelOperations(String operationType) {
        Counter.builder(NAMESPACE + ".personnel.operations")
            .description("Number of personnel operations")
            .tag("operation", operationType)
            .register(meterRegistry)
            .increment();
    }
    
    /**
     * Інкрементує лічильник переміщень
     */
    public void incrementMovements() {
        Counter.builder(NAMESPACE + ".movements.total")
            .description("Total number of movements")
            .register(meterRegistry)
            .increment();
    }
    
    /**
     * Записує час виконання операції
     */
    public <T> T recordOperation(String operationName, Supplier<T> operation) {
        try {
            return Timer.builder(NAMESPACE + ".operations.duration")
                .description("Duration of operations")
                .tag("operation", operationName)
                .register(meterRegistry)
                .recordCallable(operation::get);
        } catch (Exception e) {
            throw new RuntimeException("Error recording operation: " + operationName, e);
        }
    }
    
    /**
     * Інкрементує лічильник помилок
     */
    public void incrementErrors(String errorType) {
        Counter.builder(NAMESPACE + ".errors.total")
            .description("Total number of errors")
            .tag("type", errorType)
            .register(meterRegistry)
            .increment();
    }
}
