package ua.edu.viti.warehouse.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.warehouse.dto.request.VehicleCategoryCreateDTO;
import ua.edu.viti.warehouse.dto.response.VehicleCategoryResponseDTO;
import ua.edu.viti.warehouse.entity.VehicleCategory;
import ua.edu.viti.warehouse.exception.DuplicateResourceException;
import ua.edu.viti.warehouse.exception.ResourceNotFoundException;
import ua.edu.viti.warehouse.repository.VehicleCategoryRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class VehicleCategoryService {

    private final VehicleCategoryRepository categoryRepository;

    @Transactional
    public VehicleCategoryResponseDTO create(VehicleCategoryCreateDTO createDTO) {
        log.info("Creating new vehicle category: name={}, code={}", createDTO.getName(), createDTO.getCode());

        if (categoryRepository.existsByName(createDTO.getName())) {
            throw new DuplicateResourceException(
                    "Категорія з назвою '" + createDTO.getName() + "' вже існує в системі"
            );
        }

        if (categoryRepository.existsByCode(createDTO.getCode())) {
            throw new DuplicateResourceException(
                    "Категорія з кодом '" + createDTO.getCode() + "' вже існує в системі"
            );
        }

        VehicleCategory category = new VehicleCategory();
        category.setName(createDTO.getName());
        category.setCode(createDTO.getCode());
        category.setDescription(createDTO.getDescription());
        category.setRequiredLicense(createDTO.getRequiredLicense());
        category.setMaxLoadCapacity(createDTO.getMaxLoadCapacity());

        VehicleCategory saved = categoryRepository.save(category);
        log.info("Vehicle category created successfully with ID: {}", saved.getId());

        return toResponseDTO(saved);
    }

    public VehicleCategoryResponseDTO getById(Long id) {
        log.debug("Fetching vehicle category with ID: {}", id);

        VehicleCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Категорію з ID " + id + " не знайдено"
                ));

        return toResponseDTO(category);
    }

    public List<VehicleCategoryResponseDTO> getAll() {
        log.debug("Fetching all vehicle categories");

        return categoryRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public VehicleCategoryResponseDTO update(Long id, VehicleCategoryCreateDTO createDTO) {
        log.info("Updating vehicle category with ID: {}", id);

        VehicleCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Категорію з ID " + id + " не знайдено"
                ));

        if (!category.getName().equals(createDTO.getName()) &&
                categoryRepository.existsByName(createDTO.getName())) {
            throw new DuplicateResourceException(
                    "Категорія з назвою '" + createDTO.getName() + "' вже існує в системі"
            );
        }

        if (!category.getCode().equals(createDTO.getCode()) &&
                categoryRepository.existsByCode(createDTO.getCode())) {
            throw new DuplicateResourceException(
                    "Категорія з кодом '" + createDTO.getCode() + "' вже існує в системі"
            );
        }

        category.setName(createDTO.getName());
        category.setCode(createDTO.getCode());
        category.setDescription(createDTO.getDescription());
        category.setRequiredLicense(createDTO.getRequiredLicense());
        category.setMaxLoadCapacity(createDTO.getMaxLoadCapacity());

        VehicleCategory updated = categoryRepository.save(category);
        log.info("Vehicle category with ID {} updated successfully", id);

        return toResponseDTO(updated);
    }

    @Transactional
    public void delete(Long id) {
        log.info("Deleting vehicle category with ID: {}", id);

        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Категорію з ID " + id + " не знайдено"
            );
        }

        categoryRepository.deleteById(id);
        log.info("Vehicle category with ID {} deleted successfully", id);
    }

    private VehicleCategoryResponseDTO toResponseDTO(VehicleCategory entity) {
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
