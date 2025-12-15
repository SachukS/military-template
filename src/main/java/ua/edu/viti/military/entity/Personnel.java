package ua.edu.viti.military.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "personnel")
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Personnel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String militaryId; // Номер посвідчення

    private String firstName;
    private String lastName;

    private String rank; // Звання (поки що просто текстом для простоти)

    private LocalDate contractEndDate;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;
}