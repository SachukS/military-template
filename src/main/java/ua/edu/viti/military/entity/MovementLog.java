package ua.edu.viti.military.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "movement_log")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovementLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "personnel_id", nullable = false)
    private Personnel personnel;

    @Column(nullable = false, length = 50)
    private String operationType;  // APPOINTED, TRANSFERRED, DISCHARGED, PROMOTED

    @Column(columnDefinition = "TEXT")
    private String oldValue;  // Попередня інформація

    @Column(columnDefinition = "TEXT")
    private String newValue;  // Нова інформація

    @Column(length = 500)
    private String description;

    @Column(nullable = false, length = 100)
    private String performedBy;  // Username хто виконав операцію

    @Column(nullable = false)
    private LocalDateTime operationDate;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (operationDate == null) {
            operationDate = LocalDateTime.now();
        }
    }
}
