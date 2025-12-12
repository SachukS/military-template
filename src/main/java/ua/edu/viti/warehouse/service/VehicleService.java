package ua.edu.viti.warehouse.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.warehouse.dto.request.VehicleCreateDTO;
import ua.edu.viti.warehouse.dto.request.VehicleUpdateDTO;
import ua.edu.viti.warehouse.dto.response.DriverResponseDTO;
import ua.edu.viti.warehouse.dto.response.VehicleCategoryResponseDTO;
import ua.edu.viti.warehouse.dto.response.VehicleResponseDTO;
import ua.edu.viti.warehouse.entity.*;
import ua.edu.viti.warehouse.exception.BusinessLogicException;
import ua.edu.viti.warehouse.exception.DuplicateResourceException;
import ua.edu.viti.warehouse.exception.ResourceNotFoundException;
import ua.edu.viti.warehouse.repository.DriverRepository;
import ua.edu.viti.warehouse.repository.VehicleCategoryRepository;
import ua.edu.viti.warehouse.repository.VehicleRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final VehicleCategoryRepository categoryRepository;
    private final DriverRepository driverRepository;

    @Transactional
    public VehicleResponseDTO create(VehicleCreateDTO createDTO) {
        log.info("Creating new vehicle: model={}, registrationNumber={}",
                createDTO.getModel(), createDTO.getRegistrationNumber());

        if (vehicleRepository.existsByRegistrationNumber(createDTO.getRegistrationNumber())) {
            throw new DuplicateResourceException(
                    "Транспорт з реєстраційним номером '" + createDTO.getRegistrationNumber() +
                            "' вже існує в системі"
            );
        }

        VehicleCategory category = categoryRepository.findById(createDTO.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Категорію з ID " + createDTO.getCategoryId() + " не знайдено"
                ));

        Driver driver = null;
        if (createDTO.getDriverId() != null) {
            driver = driverRepository.findById(createDTO.getDriverId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Водія з ID " + createDTO.getDriverId() + " не знайдено"
                    ));

            // Перевірка активності водія
            if (!driver.getIsActive()) {
                throw new BusinessLogicException(
                        "Неможливо призначити неактивного водія. " +
                                "Водій знаходиться в відпустці або демобілізований."
                );
            }
        }

        Vehicle vehicle = new Vehicle();
        vehicle.setModel(createDTO.getModel());
        vehicle.setRegistrationNumber(createDTO.getRegistrationNumber());
        vehicle.setCategory(category);
        vehicle.setEngineNumber(createDTO.getEngineNumber());
        vehicle.setChassisNumber(createDTO.getChassisNumber());
        vehicle.setManufactureYear(createDTO.getManufactureYear());
        vehicle.setMileage(createDTO.getMileage());
        vehicle.setFuelType(createDTO.getFuelType());
        vehicle.setFuelConsumption(createDTO.getFuelConsumption());
        vehicle.setMaintenanceIntervalKm(createDTO.getMaintenanceIntervalKm());
        vehicle.setLastMaintenanceDate(createDTO.getLastMaintenanceDate());
        vehicle.setLastMaintenanceMileage(createDTO.getLastMaintenanceMileage());
        vehicle.setDriver(driver);
        vehicle.setStatus(VehicleStatus.OPERATIONAL);

        Vehicle saved = vehicleRepository.save(vehicle);
        log.info("Vehicle created successfully with ID: {}", saved.getId());

        return toResponseDTO(saved);
    }

    public VehicleResponseDTO getById(Long id) {
        log.debug("Fetching vehicle with ID: {}", id);

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Транспорт з ID " + id + " не знайдено"
                ));

        return toResponseDTO(vehicle);
    }

    public List<VehicleResponseDTO> getAll(VehicleStatus status, FuelType fuelType, Long categoryId) {
        log.debug("Fetching all vehicles with filters: status={}, fuelType={}, categoryId={}",
                status, fuelType, categoryId);

        List<Vehicle> vehicles;

        if (status != null && fuelType != null && categoryId != null) {
            vehicles = vehicleRepository.findByStatus(status);
            vehicles = vehicles.stream()
                    .filter(v -> v.getFuelType() == fuelType)
                    .filter(v -> v.getCategory().getId().equals(categoryId))
                    .collect(Collectors.toList());
        } else if (status != null) {
            vehicles = vehicleRepository.findByStatus(status);
        } else if (fuelType != null) {
            vehicles = vehicleRepository.findByFuelType(fuelType);
        } else if (categoryId != null) {
            vehicles = vehicleRepository.findByCategoryId(categoryId);
        } else {
            vehicles = vehicleRepository.findAll();
        }

        return vehicles.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public VehicleResponseDTO update(Long id, VehicleUpdateDTO updateDTO) {
        log.info("Updating vehicle with ID: {}", id);

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Транспорт з ID " + id + " не знайдено"
                ));

        if (updateDTO.getModel() != null) {
            vehicle.setModel(updateDTO.getModel());
        }
        if (updateDTO.getMileage() != null) {
            vehicle.setMileage(updateDTO.getMileage());
        }
        if (updateDTO.getFuelType() != null) {
            vehicle.setFuelType(updateDTO.getFuelType());
        }
        if (updateDTO.getFuelConsumption() != null) {
            vehicle.setFuelConsumption(updateDTO.getFuelConsumption());
        }
        if (updateDTO.getMaintenanceIntervalKm() != null) {
            vehicle.setMaintenanceIntervalKm(updateDTO.getMaintenanceIntervalKm());
        }
        if (updateDTO.getLastMaintenanceDate() != null) {
            vehicle.setLastMaintenanceDate(updateDTO.getLastMaintenanceDate());
        }
        if (updateDTO.getLastMaintenanceMileage() != null) {
            vehicle.setLastMaintenanceMileage(updateDTO.getLastMaintenanceMileage());
        }
        if (updateDTO.getDriverId() != null) {
            Driver driver = driverRepository.findById(updateDTO.getDriverId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Водія з ID " + updateDTO.getDriverId() + " не знайдено"
                    ));
            if (!driver.getIsActive()) {
                throw new BusinessLogicException(
                        "Неможливо призначити неактивного водія"
                );
            }
            vehicle.setDriver(driver);
        }
        if (updateDTO.getStatus() != null) {
            vehicle.setStatus(updateDTO.getStatus());
        }

        Vehicle updated = vehicleRepository.save(vehicle);
        log.info("Vehicle with ID {} updated successfully", id);

        return toResponseDTO(updated);
    }

    @Transactional
    public void delete(Long id) {
        log.info("Deleting vehicle with ID: {}", id);

        if (!vehicleRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Транспорт з ID " + id + " не знайдено"
            );
        }

        vehicleRepository.deleteById(id);
        log.info("Vehicle with ID {} deleted successfully", id);
    }


    public List<VehicleResponseDTO> findVehiclesRequiringMaintenance() {
        log.info("Finding vehicles requiring maintenance");

        return vehicleRepository.findVehiclesRequiringMaintenance()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public List<VehicleResponseDTO> getByDriver(Long driverId) {
        log.debug("Fetching vehicles assigned to driver with ID: {}", driverId);

        if (!driverRepository.existsById(driverId)) {
            throw new ResourceNotFoundException(
                    "Водія з ID " + driverId + " не знайдено"
            );
        }

        return vehicleRepository.findByDriverId(driverId)
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    private VehicleResponseDTO toResponseDTO(Vehicle entity) {
        VehicleResponseDTO dto = new VehicleResponseDTO();
        dto.setId(entity.getId());
        dto.setModel(entity.getModel());
        dto.setRegistrationNumber(entity.getRegistrationNumber());

        if (entity.getCategory() != null) {
            dto.setCategory(toCategoryDTO(entity.getCategory()));
        }

        dto.setEngineNumber(entity.getEngineNumber());
        dto.setChassisNumber(entity.getChassisNumber());
        dto.setManufactureYear(entity.getManufactureYear());
        dto.setMileage(entity.getMileage());
        dto.setFuelType(entity.getFuelType());
        dto.setFuelConsumption(entity.getFuelConsumption());
        dto.setMaintenanceIntervalKm(entity.getMaintenanceIntervalKm());
        dto.setLastMaintenanceDate(entity.getLastMaintenanceDate());
        dto.setLastMaintenanceMileage(entity.getLastMaintenanceMileage());

        if (entity.getDriver() != null) {
            dto.setDriverId(entity.getDriver().getId());
            dto.setDriverName(String.format("%s %s %s",
                    entity.getDriver().getLastName(),
                    entity.getDriver().getFirstName(),
                    entity.getDriver().getMiddleName()).trim());
        }

        dto.setStatus(entity.getStatus());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        return dto;
    }

    private VehicleCategoryResponseDTO toCategoryDTO(VehicleCategory entity) {
        VehicleCategoryResponseDTO dto = new VehicleCategoryResponseDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setCode(entity.getCode());
        dto.setDescription(entity.getDescription());
        dto.setRequiredLicense(entity.getRequiredLicense());
        dto.setMaxLoadCapacity(entity.getMaxLoadCapacity());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }
}
