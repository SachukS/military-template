package ua.edu.viti.military.dto.request;

import ua.edu.viti.military.entity.FuelType;
import ua.edu.viti.military.entity.VehicleStatus;
import java.time.LocalDate;

public class VehicleUpdateDTO {
        public @org.springframework.lang.NonNull Long getCategoryIdNonNull() {
            if (categoryId == null) throw new IllegalArgumentException("categoryId must not be null");
            return categoryId;
        }
        public @org.springframework.lang.NonNull Long getDriverIdNonNull() {
            if (driverId == null) throw new IllegalArgumentException("driverId must not be null");
            return driverId;
        }
    private String model;
    private Long categoryId;
    private String engineNumber;
    private String chassisNumber;
    private Integer manufactureYear;
    private Integer mileage;
    private FuelType fuelType;
    private Double fuelConsumption;
    private Integer maintenanceIntervalKm;
    private LocalDate lastMaintenanceDate;
    private Integer lastMaintenanceMileage;
    private Long driverId;
    private VehicleStatus status;

    public VehicleUpdateDTO() {}

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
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
