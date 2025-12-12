package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.*;
import ua.edu.viti.military.entity.FuelType;
import ua.edu.viti.military.entity.VehicleStatus;
import java.time.LocalDate;

public class VehicleCreateDTO {
        public @org.springframework.lang.NonNull Long getCategoryIdNonNull() {
            if (categoryId == null) throw new IllegalArgumentException("categoryId must not be null");
            return categoryId;
        }
        public @org.springframework.lang.NonNull Long getDriverIdNonNull() {
            if (driverId == null) throw new IllegalArgumentException("driverId must not be null");
            return driverId;
        }
    @NotBlank(message = "Модель обов'язкова")
    @Size(max = 100)
    private String model;

    @NotBlank(message = "Реєстраційний номер обов'язковий")
    @Size(max = 20)
    private String registrationNumber;

    @NotNull(message = "Категорія обов'язкова")
    @Positive
    private Long categoryId;

    @Size(max = 50)
    private String engineNumber;

    @Size(max = 50)
    private String chassisNumber;

    private Integer manufactureYear;

    @NotNull(message = "Пробіг обов'язковий")
    @PositiveOrZero
    private Integer mileage;

    @NotNull(message = "Тип палива обов'язковий")
    private FuelType fuelType;

    private Double fuelConsumption;
    private Integer maintenanceIntervalKm;
    private LocalDate lastMaintenanceDate;
    private Integer lastMaintenanceMileage;
    private Long driverId;
    private VehicleStatus status;


    public VehicleCreateDTO() {}

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }
    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
    public String getEngineNumber() { return engineNumber; }
    public void setEngineNumber(String engineNumber) { this.engineNumber = engineNumber; }
    public String getChassisNumber() { return chassisNumber; }
    public void setChassisNumber(String chassisNumber) { this.chassisNumber = chassisNumber; }
    public Integer getManufactureYear() { return manufactureYear; }
    public void setManufactureYear(Integer manufactureYear) { this.manufactureYear = manufactureYear; }
    public Integer getMileage() { return mileage; }
    public void setMileage(Integer mileage) { this.mileage = mileage; }
    public FuelType getFuelType() { return fuelType; }
    public void setFuelType(FuelType fuelType) { this.fuelType = fuelType; }
    public Double getFuelConsumption() { return fuelConsumption; }
    public void setFuelConsumption(Double fuelConsumption) { this.fuelConsumption = fuelConsumption; }
    public Integer getMaintenanceIntervalKm() { return maintenanceIntervalKm; }
    public void setMaintenanceIntervalKm(Integer maintenanceIntervalKm) { this.maintenanceIntervalKm = maintenanceIntervalKm; }
    public LocalDate getLastMaintenanceDate() { return lastMaintenanceDate; }
    public void setLastMaintenanceDate(LocalDate lastMaintenanceDate) { this.lastMaintenanceDate = lastMaintenanceDate; }
    public Integer getLastMaintenanceMileage() { return lastMaintenanceMileage; }
    public void setLastMaintenanceMileage(Integer lastMaintenanceMileage) { this.lastMaintenanceMileage = lastMaintenanceMileage; }
    public Long getDriverId() { return driverId; }
    public void setDriverId(Long driverId) { this.driverId = driverId; }
    public VehicleStatus getStatus() { return status; }
    public void setStatus(VehicleStatus status) { this.status = status; }
}
