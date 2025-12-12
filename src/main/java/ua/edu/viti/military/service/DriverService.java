package ua.edu.viti.military.service;
import org.springframework.lang.NonNull;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.request.DriverCreateDTO;
import ua.edu.viti.military.dto.response.DriverResponseDTO;
import ua.edu.viti.military.entity.Driver;
import ua.edu.viti.military.exception.DuplicateResourceException;
import ua.edu.viti.military.exception.ResourceNotFoundException;
import ua.edu.viti.military.repository.DriverRepository;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class DriverService {
    private final DriverRepository driverRepository;
    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }
    @Transactional
    public DriverResponseDTO create(DriverCreateDTO dto) {
        if (driverRepository.findByMilitaryId(dto.getMilitaryId()).isPresent()) {
            throw new DuplicateResourceException("Водій з таким військовим ID вже існує");
        }
        Driver driver = new Driver();
        driver.setMilitaryId(dto.getMilitaryId());
        driver.setFirstName(dto.getFirstName());
        driver.setLastName(dto.getLastName());
        driver.setMiddleName(dto.getMiddleName());
        driver.setRank(dto.getRank());
        driver.setLicenseNumber(dto.getLicenseNumber());
        driver.setLicenseCategories(dto.getLicenseCategories());
        driver.setLicenseExpiryDate(dto.getLicenseExpiryDate());
        driver.setPhoneNumber(dto.getPhoneNumber());
        driver.setIsActive(dto.getIsActive());
        Driver saved = driverRepository.save(driver);
        return toResponseDTO(saved);
    }
    public DriverResponseDTO getById(@NonNull Long id) {
        return driverRepository.findById(id)
                .map(this::toResponseDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Водія не знайдено"));
    }
    public List<DriverResponseDTO> getAll() {
        return driverRepository.findAll().stream().map(this::toResponseDTO).collect(Collectors.toList());
    }
    @Transactional
    public DriverResponseDTO update(@NonNull Long id, DriverCreateDTO dto) {
        Driver driver = driverRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Водія не знайдено"));
        driver.setFirstName(dto.getFirstName());
        driver.setLastName(dto.getLastName());
        driver.setMiddleName(dto.getMiddleName());
        driver.setRank(dto.getRank());
        driver.setLicenseNumber(dto.getLicenseNumber());
        driver.setLicenseCategories(dto.getLicenseCategories());
        driver.setLicenseExpiryDate(dto.getLicenseExpiryDate());
        driver.setPhoneNumber(dto.getPhoneNumber());
        driver.setIsActive(dto.getIsActive());
        Driver updated = driverRepository.save(driver);
        return toResponseDTO(updated);
    }
    @Transactional
    public void delete(@NonNull Long id) {
        if (!driverRepository.existsById(id)) {
            throw new ResourceNotFoundException("Водія не знайдено");
        }
        driverRepository.deleteById(id);
    }
    private DriverResponseDTO toResponseDTO(Driver entity) {
        return new DriverResponseDTO(
                entity.getId(),
                entity.getMilitaryId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getMiddleName(),
                entity.getRank(),
                entity.getLicenseNumber(),
                entity.getLicenseCategories(),
                entity.getLicenseExpiryDate(),
                entity.getPhoneNumber(),
                entity.getIsActive(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
