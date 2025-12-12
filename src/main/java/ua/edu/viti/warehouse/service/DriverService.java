package ua.edu.viti.warehouse.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.warehouse.dto.request.DriverCreateDTO;
import ua.edu.viti.warehouse.dto.request.DriverUpdateDTO;
import ua.edu.viti.warehouse.dto.response.DriverResponseDTO;
import ua.edu.viti.warehouse.entity.Driver;
import ua.edu.viti.warehouse.exception.DuplicateResourceException;
import ua.edu.viti.warehouse.exception.ResourceNotFoundException;
import ua.edu.viti.warehouse.repository.DriverRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class DriverService {

    private final DriverRepository driverRepository;

    @Transactional
    public DriverResponseDTO create(DriverCreateDTO createDTO) {
        log.info("Creating new driver: militaryId={}, lastName={}",
                createDTO.getMilitaryId(), createDTO.getLastName());

        // Перевірка унікальності військового ID
        if (driverRepository.existsByMilitaryId(createDTO.getMilitaryId())) {
            throw new DuplicateResourceException(
                    "Водій з військовим ID '" + createDTO.getMilitaryId() + "' вже існує в системі"
            );
        }

        // Перевірка унікальності номера посвідчення (якщо вказаний)
        if (createDTO.getLicenseNumber() != null &&
                driverRepository.existsByLicenseNumber(createDTO.getLicenseNumber())) {
            throw new DuplicateResourceException(
                    "Водій з номером посвідчення '" + createDTO.getLicenseNumber() +
                            "' вже існує в системі"
            );
        }

        // Створення нового Entity
        Driver driver = new Driver();
        driver.setMilitaryId(createDTO.getMilitaryId());
        driver.setFirstName(createDTO.getFirstName());
        driver.setLastName(createDTO.getLastName());
        driver.setMiddleName(createDTO.getMiddleName());
        driver.setRank(createDTO.getRank());
        driver.setLicenseNumber(createDTO.getLicenseNumber());
        driver.setLicenseCategories(createDTO.getLicenseCategories());
        driver.setLicenseExpiryDate(createDTO.getLicenseExpiryDate());
        driver.setPhoneNumber(createDTO.getPhoneNumber());
        driver.setIsActive(createDTO.getIsActive() != null ? createDTO.getIsActive() : true);

        Driver saved = driverRepository.save(driver);
        log.info("Driver created successfully with ID: {}", saved.getId());

        return toResponseDTO(saved);
    }

    public DriverResponseDTO getById(Long id) {
        log.debug("Fetching driver with ID: {}", id);

        Driver driver = driverRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Водія з ID " + id + " не знайдено"
                ));

        return toResponseDTO(driver);
    }

    public List<DriverResponseDTO> getAll(Boolean isActive, String lastName) {
        log.debug("Fetching all drivers with filters: isActive={}, lastName={}", isActive, lastName);

        List<Driver> drivers;

        if (isActive != null && lastName != null) {
            drivers = driverRepository.findByIsActive(isActive);
            drivers = drivers.stream()
                    .filter(d -> d.getLastName() != null && d.getLastName().contains(lastName))
                    .collect(Collectors.toList());
        } else if (isActive != null) {
            drivers = driverRepository.findByIsActive(isActive);
        } else if (lastName != null) {
            drivers = driverRepository.findByLastNameContainingIgnoreCase(lastName);
        } else {
            drivers = driverRepository.findAll();
        }

        return drivers.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public DriverResponseDTO update(Long id, DriverUpdateDTO updateDTO) {
        log.info("Updating driver with ID: {}", id);

        Driver driver = driverRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Водія з ID " + id + " не знайдено"
                ));

        // Оновлення тільки переданих полів
        if (updateDTO.getFirstName() != null) {
            driver.setFirstName(updateDTO.getFirstName());
        }
        if (updateDTO.getLastName() != null) {
            driver.setLastName(updateDTO.getLastName());
        }
        if (updateDTO.getMiddleName() != null) {
            driver.setMiddleName(updateDTO.getMiddleName());
        }
        if (updateDTO.getRank() != null) {
            driver.setRank(updateDTO.getRank());
        }
        if (updateDTO.getLicenseNumber() != null) {
            // Перевірка унікальності нового номера посвідчення
            if (!driver.getLicenseNumber().equals(updateDTO.getLicenseNumber()) &&
                    driverRepository.existsByLicenseNumber(updateDTO.getLicenseNumber())) {
                throw new DuplicateResourceException(
                        "Водій з номером посвідчення '" + updateDTO.getLicenseNumber() +
                                "' вже існує в системі"
                );
            }
            driver.setLicenseNumber(updateDTO.getLicenseNumber());
        }
        if (updateDTO.getLicenseCategories() != null) {
            driver.setLicenseCategories(updateDTO.getLicenseCategories());
        }
        if (updateDTO.getLicenseExpiryDate() != null) {
            driver.setLicenseExpiryDate(updateDTO.getLicenseExpiryDate());
        }
        if (updateDTO.getPhoneNumber() != null) {
            driver.setPhoneNumber(updateDTO.getPhoneNumber());
        }
        if (updateDTO.getIsActive() != null) {
            driver.setIsActive(updateDTO.getIsActive());
        }

        Driver updated = driverRepository.save(driver);
        log.info("Driver with ID {} updated successfully", id);

        return toResponseDTO(updated);
    }

    @Transactional
    public void delete(Long id) {
        log.info("Deleting driver with ID: {}", id);

        if (!driverRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Водія з ID " + id + " не знайдено"
            );
        }

        driverRepository.deleteById(id);
        log.info("Driver with ID {} deleted successfully", id);
    }

    public List<DriverResponseDTO> findDriversWithExpiringLicenses(int daysThreshold) {
        log.info("Finding drivers with licenses expiring in {} days", daysThreshold);

        LocalDate thresholdDate = LocalDate.now().plusDays(daysThreshold);

        return driverRepository.findByLicenseExpiryDateBefore(thresholdDate)
                .stream()
                .filter(d -> d.getLicenseExpiryDate() != null && d.getLicenseExpiryDate().isAfter(LocalDate.now()))
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public List<DriverResponseDTO> findActiveDriversWithValidLicenses() {
        log.debug("Finding active drivers with valid licenses");

        return driverRepository.findByIsActiveAndLicenseExpiryDateAfter(true, LocalDate.now())
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    private DriverResponseDTO toResponseDTO(Driver entity) {
        DriverResponseDTO dto = new DriverResponseDTO();
        dto.setId(entity.getId());
        dto.setMilitaryId(entity.getMilitaryId());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setMiddleName(entity.getMiddleName());
        dto.setRank(entity.getRank());
        dto.setLicenseNumber(entity.getLicenseNumber());
        dto.setLicenseCategories(entity.getLicenseCategories());
        dto.setLicenseExpiryDate(entity.getLicenseExpiryDate());
        dto.setPhoneNumber(entity.getPhoneNumber());
        dto.setIsActive(entity.getIsActive());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }
}
