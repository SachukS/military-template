package ua.edu.viti.military.dto.response;

import ua.edu.viti.military.entity.FuelType;
import ua.edu.viti.military.entity.VehicleStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class VehicleResponseDTO {
        public VehicleResponseDTO(Long id, String model, String registrationNumber, VehicleCategoryResponseDTO category, String engineNumber, String chassisNumber, Integer manufactureYear, Integer mileage, FuelType fuelType, Double fuelConsumption, Integer maintenanceIntervalKm, LocalDate lastMaintenanceDate, Integer lastMaintenanceMileage, DriverResponseDTO driver, VehicleStatus status, LocalDateTime createdAt, LocalDateTime updatedAt) {
            this.id = id;
            this.model = model;
            this.registrationNumber = registrationNumber;
            this.category = category;
            this.engineNumber = engineNumber;
            this.chassisNumber = chassisNumber;
            this.manufactureYear = manufactureYear;
            this.mileage = mileage;
            this.fuelType = fuelType;
            this.fuelConsumption = fuelConsumption;
            this.maintenanceIntervalKm = maintenanceIntervalKm;
            this.lastMaintenanceDate = lastMaintenanceDate;
            this.lastMaintenanceMileage = lastMaintenanceMileage;
            this.driver = driver;
            this.status = status;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
        }
    private Long id;
    private String model;
    private String registrationNumber;
    private VehicleCategoryResponseDTO category;
    private String engineNumber;
    private String chassisNumber;
    private Integer manufactureYear;
    private Integer mileage;
    private FuelType fuelType;
    private Double fuelConsumption;
    private Integer maintenanceIntervalKm;
    private LocalDate lastMaintenanceDate;
    private Integer lastMaintenanceMileage;
    private DriverResponseDTO driver;
    private VehicleStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public VehicleResponseDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }
    public VehicleCategoryResponseDTO getCategory() { return category; }
    public void setCategory(VehicleCategoryResponseDTO category) { this.category = category; }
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
    public DriverResponseDTO getDriver() { return driver; }
    public void setDriver(DriverResponseDTO driver) { this.driver = driver; }
    public VehicleStatus getStatus() { return status; }
    public void setStatus(VehicleStatus status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
