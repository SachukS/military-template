package ua.edu.viti.military.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "SupplyCategories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SupplyCategories {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 40)
    @Column(nullable = false, unique = true, length = 40)
    private String name; // найменування озброєння чи техніки

    @NotBlank
    @Size(max = 20)
    @Column(nullable = false, unique = true, length = 20)
    private String code; // короткий код типу Автомат калашникова 74 = AK-74

    @Size(max = 500)
    @Column(length = 500)
    private String description; //опис озброєння

    private Boolean requiresColdStorage; //  чи потрібне холодне зберігання

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt; //створення

    @UpdateTimestamp
    private LocalDateTime updatedAt; //оновлення
}
