package ua.edu.viti.military.dto.request;
import jakarta.validation.constraints.*;
import lombok.Data;
import ua.edu.viti.military.entity.HazardClass;
import java.time.LocalDate;
@Data
public class SupplyItemCreateDTO {
    @NotBlank @Size(max = 200) private String name;
    @NotBlank @Size(max = 50) private String batchNumber;
    @NotNull @Positive private Long categoryId;
    @NotNull @Positive private Integer quantity;
    private String unit = "шт";
    @Future private LocalDate expirationDate;
    @NotNull private HazardClass hazardClass;
    private String storageConditions;
    private Long warehouseId;
}
