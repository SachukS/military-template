package ua.edu.viti.military.service;
import org.springframework.lang.NonNull;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.request.VehicleCategoryCreateDTO;
import ua.edu.viti.military.dto.response.VehicleCategoryResponseDTO;
import ua.edu.viti.military.entity.VehicleCategory;
import ua.edu.viti.military.exception.DuplicateResourceException;
import ua.edu.viti.military.exception.ResourceNotFoundException;
import ua.edu.viti.military.repository.VehicleCategoryRepository;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class VehicleCategoryService {
    private final VehicleCategoryRepository categoryRepository;
    public VehicleCategoryService(VehicleCategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    @Transactional
    public VehicleCategoryResponseDTO create(VehicleCategoryCreateDTO dto) {
        if (categoryRepository.existsByCode(dto.getCode())) {
            throw new DuplicateResourceException("Категорія з таким кодом вже існує");
        }
        VehicleCategory category = new VehicleCategory();
        category.setName(dto.getName());
        category.setCode(dto.getCode());
        category.setDescription(dto.getDescription());
        category.setRequiredLicense(dto.getRequiredLicense());
        category.setMaxLoadCapacity(dto.getMaxLoadCapacity());
        VehicleCategory saved = categoryRepository.save(category);
        return toResponseDTO(saved);
    }
    public VehicleCategoryResponseDTO getById(@NonNull Long id) {
        return categoryRepository.findById(id)
                .map(this::toResponseDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Категорію не знайдено"));
    }
    public List<VehicleCategoryResponseDTO> getAll() {
        return categoryRepository.findAll().stream().map(this::toResponseDTO).collect(Collectors.toList());
    }
    @Transactional
    public VehicleCategoryResponseDTO update(@NonNull Long id, VehicleCategoryCreateDTO dto) {
        VehicleCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Категорію не знайдено"));
        category.setName(dto.getName());
        category.setCode(dto.getCode());
        category.setDescription(dto.getDescription());
        category.setRequiredLicense(dto.getRequiredLicense());
        category.setMaxLoadCapacity(dto.getMaxLoadCapacity());
        VehicleCategory updated = categoryRepository.save(category);
        return toResponseDTO(updated);
    }
    @Transactional
    public void delete(@NonNull Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Категорію не знайдено");
        }
        categoryRepository.deleteById(id);
    }
    private VehicleCategoryResponseDTO toResponseDTO(VehicleCategory entity) {
        return new VehicleCategoryResponseDTO(
                entity.getId(),
                entity.getName(),
                entity.getCode(),
                entity.getDescription(),
                entity.getRequiredLicense(),
                entity.getMaxLoadCapacity(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
