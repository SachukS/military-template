package ua.edu.viti.warehouse.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ua.edu.viti.warehouse.entity.FuelType;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO для створення нового військового транспорту")
public class VehicleCreateDTO {

    @Schema(description = "Модель транспорту", example = "КрАЗ-6322", required = true)
    @NotBlank(message = "Модель транспорту обов'язкова")
    @Size(max = 100, message = "Модель не може бути довшою за 100 символів")
    private String model;

    @Schema(description = "Реєстраційний номер", example = "АА1234ВВ", required = true)
    @NotBlank(message = "Реєстраційний номер обов'язковий")
    @Size(max = 20, message = "Реєстраційний номер не може бути довшим за 20 символів")
    private String registrationNumber;

    @Schema(description = "ID категорії транспорту", example = "1", required = true)
    @NotNull(message = "ID категорії обов'язковий")
    @Positive(message = "ID категорії має бути позитивним")
    private Long categoryId;

    @Schema(description = "Номер двигуна", example = "ЯМЗ-238 № 123456", required = false)
    @Size(max = 50, message = "Номер двигуна не може бути довшим за 50 символів")
    private String engineNumber;

    @Schema(description = "Номер шасі", example = "КрАЗ-6322 № 789012", required = false)
    @Size(max = 50, message = "Номер шасі не може бути довшим за 50 символів")
    private String chassisNumber;

    @Schema(description = "Рік виробництва", example = "2015", required = false)
    @Positive(message = "Рік виробництва має бути позитивним")
    private Integer manufactureYear;

    @Schema(description = "Поточний пробіг у км", example = "85400", required = true)
    @NotNull(message = "Пробіг обов'язковий")
    @PositiveOrZero(message = "Пробіг не може бути від'ємним")
    private Integer mileage;

    @Schema(description = "Тип палива", example = "DIESEL", required = true)
    @NotNull(message = "Тип палива обов'язковий")
    private FuelType fuelType;

    @Schema(description = "Витрата палива л/100км", example = "28.5", required = false)
    @Positive(message = "Витрата палива має бути позитивною")
    private Double fuelConsumption;

    @Schema(description = "Інтервал ТО у км", example = "10000", required = false)
    @Positive(message = "Інтервал ТО має бути позитивним")
    private Integer maintenanceIntervalKm;

    @Schema(description = "Дата останнього ТО", example = "2024-10-15", required = false)
    @PastOrPresent(message = "Дата ТО не може бути в майбутньому")
    private LocalDate lastMaintenanceDate;

    @Schema(description = "Пробіг при останньому ТО (км)", example = "82000", required = false)
    @PositiveOrZero(message = "Пробіг при ТО не може бути від'ємним")
    private Integer lastMaintenanceMileage;

    @Schema(description = "ID водія", example = "1", required = false)
    @Positive(message = "ID водія має бути позитивним")
    private Long driverId;
}
