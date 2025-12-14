package ua.edu.viti.military.dto.response;

import lombok.Data;
import ua.edu.viti.military.entity.MovementType;

import java.time.LocalDateTime;

@Data
public class MovementResponseDTO {

    private Long id;

    // Матеріал
    private Long itemId;
    private String itemName;

    // Тип операції
    private MovementType type;

    // Кількість
    private Integer quantity;

    // Дані отримувача (для ISSUE)
    private String recipientName;
    private String recipientUnit;

    // Додаткова інформація
    private String notes;

    // Аудит
    private String performedBy;
    private LocalDateTime performedAt;
}
