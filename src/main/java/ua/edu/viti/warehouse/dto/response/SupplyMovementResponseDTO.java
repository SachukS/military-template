package ua.edu.viti.warehouse.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplyMovementResponseDTO {
    private Long id;
    private Long itemId;
    private String itemName;
    private String itemBatchNumber;
    private String type;
    private Integer quantity;
    private String recipientName;
    private String recipientUnit;
    private String notes;
    private String performedBy;
    private LocalDateTime performedAt;
    private Long version;
}
