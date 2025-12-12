package ua.edu.viti.warehouse.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ua.edu.viti.warehouse.entity.FuelType;
import ua.edu.viti.warehouse.entity.VehicleStatus;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO для оновлення військового транспорту (часткове оновлення)")
public class VehicleUpdateDTO {

    @Schema(description = "Модель транспорту", example = "КрАЗ-6322")
    @Size(max = 100, message = "Модель не може бути довшою за 100 символів")
    private String model;

    @Schema(description = "Поточний пробіг у км", example = "85400")
    @PositiveOrZero(message = "Пробіг не може бути від'ємним")
    private Integer mileage;

    @Schema(description = "Тип палива", example = "DIESEL")
    private FuelType fuelType;

    @Schema(description = "Витрата палива л/100км", example = "28.5")
    @Positive(message = "Витрата палива має бути позитивною")
    private Double fuelConsumption;

    @Schema(description = "Інтервал ТО у км", example = "10000")
    @Positive(message = "Інтервал ТО має бути позитивним")
    private Integer maintenanceIntervalKm;

    @Schema(description = "Дата останнього ТО", example = "2024-10-15")
    @PastOrPresent(message = "Дата ТО не може бути в майбутньому")
    private LocalDate lastMaintenanceDate;

    @Schema(description = "Пробіг при останньому ТО (км)", example = "82000")
    @PositiveOrZero(message = "Пробіг при ТО не може бути від'ємним")
    private Integer lastMaintenanceMileage;

    @Schema(description = "ID водія", example = "1")
    @Positive(message = "ID водія має бути позитивним")
    private Long driverId;

    @Schema(description = "Статус транспорту", example = "OPERATIONAL")
    private VehicleStatus status;
}
