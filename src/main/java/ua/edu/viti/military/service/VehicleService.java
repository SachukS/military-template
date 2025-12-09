package ua.edu.viti.military.service;

import ua.edu.viti.military.dto.response.VehicleCategoryResponseDTO;
import ua.edu.viti.military.dto.response.DriverResponseDTO;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.request.VehicleCreateDTO;
import ua.edu.viti.military.dto.request.VehicleUpdateDTO;
import ua.edu.viti.military.dto.response.VehicleResponseDTO;
import ua.edu.viti.military.entity.*;
import ua.edu.viti.military.exception.BusinessLogicException;
import ua.edu.viti.military.exception.DuplicateResourceException;
import ua.edu.viti.military.exception.ResourceNotFoundException;
import ua.edu.viti.military.repository.DriverRepository;
import ua.edu.viti.military.repository.VehicleCategoryRepository;
import ua.edu.viti.military.repository.VehicleRepository;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class VehicleService {
    private final VehicleRepository vehicleRepository;
    private final VehicleCategoryRepository categoryRepository;
    private final DriverRepository driverRepository;
    public VehicleService(VehicleRepository vehicleRepository, VehicleCategoryRepository categoryRepository, DriverRepository driverRepository) {
        this.vehicleRepository = vehicleRepository;
        this.categoryRepository = categoryRepository;
        this.driverRepository = driverRepository;
    }
    @Transactional
    public VehicleResponseDTO create(VehicleCreateDTO dto) {
        if (vehicleRepository.existsByRegistrationNumber(dto.getRegistrationNumber())) {
            throw new DuplicateResourceException("Транспорт з таким реєстраційним номером вже існує");
        }
        if (dto.getCategoryId() == null) {
            throw new BusinessLogicException("CategoryId must not be null");
        }
        VehicleCategory category = categoryRepository.findById(dto.getCategoryIdNonNull())
            .orElseThrow(() -> new ResourceNotFoundException("Категорію не знайдено"));
        Driver driver = null;
        if (dto.getDriverId() != null) {
            driver = driverRepository.findById(dto.getDriverIdNonNull())
                .orElseThrow(() -> new ResourceNotFoundException("Водія не знайдено"));
            if (driver.getIsActive() == null || !driver.getIsActive()) {
                throw new BusinessLogicException("Не можна призначити неактивного водія");
            }
        }
        Vehicle vehicle = new Vehicle();
        vehicle.setModel(dto.getModel());
        vehicle.setRegistrationNumber(dto.getRegistrationNumber());
        vehicle.setCategory(category);
        vehicle.setEngineNumber(dto.getEngineNumber());
        vehicle.setChassisNumber(dto.getChassisNumber());
        vehicle.setManufactureYear(dto.getManufactureYear());
        vehicle.setMileage(dto.getMileage());
        vehicle.setFuelType(dto.getFuelType());
        vehicle.setFuelConsumption(dto.getFuelConsumption());
        vehicle.setMaintenanceIntervalKm(dto.getMaintenanceIntervalKm());
        vehicle.setLastMaintenanceDate(dto.getLastMaintenanceDate());
        vehicle.setLastMaintenanceMileage(dto.getLastMaintenanceMileage());
        vehicle.setDriver(driver);
        vehicle.setStatus(dto.getStatus() != null ? dto.getStatus() : VehicleStatus.OPERATIONAL);
        Vehicle saved = vehicleRepository.save(vehicle);
        return toResponseDTO(saved);
    }
    public VehicleResponseDTO getById(@NonNull Long id) {
        return vehicleRepository.findById(id)
                .map(this::toResponseDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Транспорт не знайдено"));
    }
    public List<VehicleResponseDTO> getAll() {
        return vehicleRepository.findAll().stream().map(this::toResponseDTO).collect(Collectors.toList());
    }
    @Transactional
    public VehicleResponseDTO update(@NonNull Long id, VehicleUpdateDTO dto) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Транспорт не знайдено"));
        if (dto.getModel() != null) vehicle.setModel(dto.getModel());
        if (dto.getCategoryId() != null) {
            VehicleCategory category = categoryRepository.findById(dto.getCategoryIdNonNull())
                .orElseThrow(() -> new ResourceNotFoundException("Категорію не знайдено"));
            vehicle.setCategory(category);
        }
        if (dto.getEngineNumber() != null) vehicle.setEngineNumber(dto.getEngineNumber());
        if (dto.getChassisNumber() != null) vehicle.setChassisNumber(dto.getChassisNumber());
        if (dto.getManufactureYear() != null) vehicle.setManufactureYear(dto.getManufactureYear());
        if (dto.getMileage() != null) vehicle.setMileage(dto.getMileage());
        if (dto.getFuelType() != null) vehicle.setFuelType(dto.getFuelType());
        if (dto.getFuelConsumption() != null) vehicle.setFuelConsumption(dto.getFuelConsumption());
        if (dto.getMaintenanceIntervalKm() != null) vehicle.setMaintenanceIntervalKm(dto.getMaintenanceIntervalKm());
        if (dto.getLastMaintenanceDate() != null) vehicle.setLastMaintenanceDate(dto.getLastMaintenanceDate());
        if (dto.getLastMaintenanceMileage() != null) vehicle.setLastMaintenanceMileage(dto.getLastMaintenanceMileage());
        if (dto.getDriverId() != null) {
            Driver driver = driverRepository.findById(dto.getDriverIdNonNull())
                    .orElseThrow(() -> new ResourceNotFoundException("Водія не знайдено"));
            if (driver.getIsActive() == null || !driver.getIsActive()) {
                throw new BusinessLogicException("Не можна призначити неактивного водія");
            }
            vehicle.setDriver(driver);
        }
        if (dto.getStatus() != null) vehicle.setStatus(dto.getStatus());
        Vehicle updated = vehicleRepository.save(vehicle);
        if (updated == null) throw new IllegalStateException("Failed to save vehicle");
        return toResponseDTO(updated);
    }
    @Transactional
    public void delete(@NonNull Long id) {
        if (!vehicleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Транспорт не знайдено");
        }
        vehicleRepository.deleteById(id);
    }
    public List<VehicleResponseDTO> findRequiringMaintenance() {
        return vehicleRepository.findVehiclesRequiringMaintenance().stream().map(this::toResponseDTO).collect(Collectors.toList());
    }
    private VehicleResponseDTO toResponseDTO(Vehicle entity) {
        VehicleCategoryResponseDTO categoryDTO = new VehicleCategoryResponseDTO(
                entity.getCategory().getId(),
                entity.getCategory().getName(),
                entity.getCategory().getCode(),
                entity.getCategory().getDescription(),
                entity.getCategory().getRequiredLicense(),
                entity.getCategory().getMaxLoadCapacity(),
                entity.getCategory().getCreatedAt(),
                entity.getCategory().getUpdatedAt()
        );
        DriverResponseDTO driverDTO = null;
        if (entity.getDriver() != null) {
            Driver d = entity.getDriver();
            driverDTO = new DriverResponseDTO(
                    d.getId(), d.getMilitaryId(), d.getFirstName(), d.getLastName(), d.getMiddleName(), d.getRank(),
                    d.getLicenseNumber(), d.getLicenseCategories(), d.getLicenseExpiryDate(), d.getPhoneNumber(), d.getIsActive(), d.getCreatedAt(), d.getUpdatedAt()
            );
        }
        return new VehicleResponseDTO(
                entity.getId(),
                entity.getModel(),
                entity.getRegistrationNumber(),
                categoryDTO,
                entity.getEngineNumber(),
                entity.getChassisNumber(),
                entity.getManufactureYear(),
                entity.getMileage(),
                entity.getFuelType(),
                entity.getFuelConsumption(),
                entity.getMaintenanceIntervalKm(),
                entity.getLastMaintenanceDate(),
                entity.getLastMaintenanceMileage(),
                driverDTO,
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
