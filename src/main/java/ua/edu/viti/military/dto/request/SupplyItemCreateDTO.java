package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ua.edu.viti.military.entity.HazardClass;
import ua.edu.viti.military.validation.OnCreate;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplyItemCreateDTO {

    @NotBlank(groups = OnCreate.class, message = "Назва обов'язкова при створенні")
    @Size(max = 200, groups = OnCreate.class)
    private String name;

    @NotBlank(groups = OnCreate.class, message = "Номер партії обов'язковий")
    @Size(max = 50, groups = OnCreate.class)
    private String batchNumber;

    @NotNull(groups = OnCreate.class, message = "Категорія обов'язкова")
    @Positive(groups = OnCreate.class)
    private Long categoryId;

    @NotNull(groups = OnCreate.class, message = "Кількість обов'язкова")
    @Positive(groups = OnCreate.class)
    private Integer quantity;

    @Size(max = 20)
    private String unit = "шт";

    @Future(message = "Термін придатності має бути в майбутньому")
    private LocalDate expirationDate;

    @NotNull(message = "Клас небезпеки обов'язковий")
    private HazardClass hazardClass;

    @Size(max = 200)
    private String storageConditions;

    private Long warehouseId; // Може бути NULL
}
