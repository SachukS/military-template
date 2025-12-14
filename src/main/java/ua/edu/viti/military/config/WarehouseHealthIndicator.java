package ua.edu.viti.military.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class WarehouseHealthIndicator implements HealthIndicator {

    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    public Health health() {
        try {
            // Перевірити Redis
            redisTemplate.opsForValue().set("health:check", "ok");
            String value = (String) redisTemplate.opsForValue().get("health:check");

            if ("ok".equals(value)) {
                return Health.up()
                        .withDetail("redis", "Connected")
                        .withDetail("cache", "Available")
                        .build();
            } else {
                return Health.down()
                        .withDetail("redis", "Connection issue")
                        .build();
            }

        } catch (Exception e) {
            return Health.down()
                    .withDetail("redis", "Down")
                    .withException(e)
                    .build();
        }
    }
}