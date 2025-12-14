package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ua.edu.viti.military.entity.ItemStatus;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplyItemUpdateDTO {

    @Size(max = 200)
    private String name;

    @Positive
    private Integer quantity;

    @Future
    private LocalDate expirationDate;

    @Size(max = 200)
    private String storageConditions;

    private Long warehouseId;

    private ItemStatus status;
}
