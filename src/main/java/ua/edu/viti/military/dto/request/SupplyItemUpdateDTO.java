package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
import ua.edu.viti.military.entity.HazardClass;
import ua.edu.viti.military.entity.ItemStatus;
import java.time.LocalDate;

@Data
public class SupplyItemUpdateDTO {
    @Size(max = 200)
    private String name;

    @Size(max = 50)
    private String batchNumber;

    @Positive
    private Long categoryId;

    @Positive
    private Integer quantity;

    private String unit;

    @Future
    private LocalDate expirationDate;

    private HazardClass hazardClass;

    private String storageConditions;

    private Long warehouseId;

    private ItemStatus status; // Додали статус, щоб можна було списувати товар
}
