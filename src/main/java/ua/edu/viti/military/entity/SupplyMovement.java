package ua.edu.viti.military.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import ua.edu.viti.military.entity.SupplyItems;

import java.time.LocalDateTime;

@Entity
@Table(name = "supply_movements")
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplyMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false)
    private SupplyItems item;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private MovementType type;  // ISSUE, RETURN, WRITE_OFF

    @Column(nullable = false)
    private Integer quantity;  // Кількість (позитивна або негативна)

    @Column(length = 100)
    private String recipientName;  // Кому видано (якщо ISSUE)

    @Column(length = 50)
    private String recipientUnit;  // Підрозділ отримувача

    @Column(length = 500)
    private String notes;  // Примітки

    @Column(length = 100)
    private String performedBy;  // Хто виконав операцію

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime performedAt;

    // ВАЖЛИВО: Optimistic Locking
    @Version
    private Long version;
}