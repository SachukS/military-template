package ua.edu.viti.warehouse.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ua.edu.viti.warehouse.entity.FuelType;
import ua.edu.viti.warehouse.entity.VehicleStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Інформація про військовий транспорт")
public class VehicleResponseDTO {

    @Schema(description = "Унікальний ідентифікатор транспорту", example = "1")
    private Long id;

    @Schema(description = "Модель транспорту", example = "КрАЗ-6322")
    private String model;

    @Schema(description = "Реєстраційний номер", example = "АА1234ВВ")
    private String registrationNumber;

    @Schema(description = "Категорія транспорту")
    private VehicleCategoryResponseDTO category;

    @Schema(description = "Номер двигуна", example = "ЯМЗ-238 № 123456")
    private String engineNumber;

    @Schema(description = "Номер шасі (кузова)", example = "КрАЗ-6322 № 789012")
    private String chassisNumber;

    @Schema(description = "Рік виробництва", example = "2015")
    private Integer manufactureYear;

    @Schema(description = "Поточний пробіг у км", example = "85400")
    private Integer mileage;

    @Schema(description = "Тип палива", example = "DIESEL")
    private FuelType fuelType;

    @Schema(description = "Витрата палива л/100км", example = "28.5")
    private Double fuelConsumption;

    @Schema(description = "Інтервал ТО у км", example = "10000")
    private Integer maintenanceIntervalKm;

    @Schema(description = "Дата останнього ТО", example = "2024-10-15")
    private LocalDate lastMaintenanceDate;

    @Schema(description = "Пробіг при останньому ТО (км)", example = "82000")
    private Integer lastMaintenanceMileage;

    @Schema(description = "ID водія", example = "1")
    private Long driverId;

    @Schema(description = "ПІБ водія", example = "Іванов Іван Іванович")
    private String driverName;

    @Schema(description = "Статус транспорту", example = "OPERATIONAL")
    private VehicleStatus status;

    @Schema(description = "Дата створення запису", example = "2024-12-01T14:30:00")
    private LocalDateTime createdAt;

    @Schema(description = "Дата останнього оновлення запису", example = "2024-12-01T14:30:00")
    private LocalDateTime updatedAt;

    public Integer getKmSinceLastMaintenance() {
        if (lastMaintenanceMileage == null) {
            return mileage;
        }
        return mileage - lastMaintenanceMileage;
    }

    public Boolean isMaintenanceRequired() {
        if (maintenanceIntervalKm == null || lastMaintenanceMileage == null) {
            return false;
        }
        return getKmSinceLastMaintenance() >= maintenanceIntervalKm;
    }
}
