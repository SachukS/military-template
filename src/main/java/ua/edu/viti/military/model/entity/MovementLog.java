package ua.edu.viti.military.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * Сутність для аудиту переміщень персоналу
 * Ведення облік всіх переміщень персоналу між підрозділами
 */
@Entity
@Table(name = "movement_log", indexes = {
    @Index(name = "idx_movement_log_personnel", columnList = "personnel_id"),
    @Index(name = "idx_movement_log_from_unit", columnList = "from_unit_id"),
    @Index(name = "idx_movement_log_to_unit", columnList = "to_unit_id"),
    @Index(name = "idx_movement_log_date", columnList = "movement_date")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
public class MovementLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Version для Optimistic Locking
     */
    @Version
    @Column(name = "version")
    private Long version;

    /**
     * Військовослужбовець, який переміщується
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "personnel_id", nullable = false)
    private Personnel personnel;

    /**
     * Підрозділ з якого переміщується персонал
     * Може бути NULL при першому призначенню
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "from_unit_id")
    private MilitaryUnit fromUnit;

    /**
     * Підрозділ в який переміщується персонал
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_unit_id", nullable = false)
    private MilitaryUnit toUnit;

    /**
     * Дата та час переміщення
     */
    @Column(name = "movement_date", nullable = false)
    private LocalDateTime movementDate;

    /**
     * Тип переміщення (ASSIGNMENT, TRANSFER, PROMOTION, DISCHARGE)
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "movement_type", nullable = false, length = 50)
    private MovementType movementType;

    /**
     * Причина переміщення
     */
    @Column(name = "reason", length = 500)
    private String reason;

    /**
     * Користувач, який зареєстрував переміщення
     */
    @Column(name = "created_by", nullable = false, length = 100)
    private String createdBy;

    /**
     * Дата створення запису
     */
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Тип переміщення персоналу
     */
    public enum MovementType {
        ASSIGNMENT,   // Призначення на посаду
        TRANSFER,     // Передислокація
        PROMOTION,    // Просування по службі
        DISCHARGE     // Звільнення зі служби
    }
}
