package ua.edu.viti.warehouse.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Інформація про категорію військового транспорту")
public class VehicleCategoryResponseDTO {

    @Schema(description = "Унікальний ідентифікатор категорії", example = "1")
    private Long id;

    @Schema(description = "Назва категорії", example = "Вантажна техніка")
    private String name;

    @Schema(description = "Код категорії", example = "CARGO")
    private String code;

    @Schema(description = "Опис категорії", example = "Вантажні автомобілі та тягачі для транспортування вантажів")
    private String description;

    @Schema(description = "Необхідна категорія водійських прав", example = "C")
    private String requiredLicense;

    @Schema(description = "Максимальна вантажопідйомність у кг", example = "10000")
    private Integer maxLoadCapacity;

    @Schema(description = "Дата створення запису", example = "2024-12-01T14:30:00")
    private LocalDateTime createdAt;

    @Schema(description = "Дата останнього оновлення запису", example = "2024-12-01T14:30:00")
    private LocalDateTime updatedAt;
}
