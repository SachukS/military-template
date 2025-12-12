package ua.edu.viti.warehouse.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO для створення нової категорії військового транспорту")
public class VehicleCategoryCreateDTO {

    @Schema(description = "Назва категорії", example = "Вантажна техніка", required = true)
    @NotBlank(message = "Назва категорії обов'язкова")
    @Size(max = 100, message = "Назва не може бути довшою за 100 символів")
    private String name;

    @Schema(description = "Код категорії", example = "CARGO", required = true)
    @NotBlank(message = "Код категорії обов'язковий")
    @Size(max = 20, message = "Код не може бути довшим за 20 символів")
    private String code;

    @Schema(description = "Опис категорії", example = "Вантажні автомобілі та тягачі", required = false)
    @Size(max = 500, message = "Опис не може бути довшим за 500 символів")
    private String description;

    @Schema(description = "Необхідна категорія водійських прав", example = "C", required = false)
    @Size(max = 20, message = "Категорія прав не може бути довшою за 20 символів")
    private String requiredLicense;

    @Schema(description = "Максимальна вантажопідйомність у кг", example = "10000", required = false)
    @Positive(message = "Вантажопідйомність має бути позитивною")
    private Integer maxLoadCapacity;
}
