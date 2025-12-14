package ua.edu.viti.warehouse.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.warehouse.dto.request.SupplyCategoryCreateDTO;
import ua.edu.viti.warehouse.dto.response.SupplyCategoryResponseDTO;
import ua.edu.viti.warehouse.entity.SupplyCategory;
import ua.edu.viti.warehouse.exception.DuplicateResourceException;
import ua.edu.viti.warehouse.exception.ResourceNotFoundException;
import ua.edu.viti.warehouse.repository.SupplyCategoryRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class SupplyCategoryService {

    private final SupplyCategoryRepository categoryRepository;

    @Transactional
    public SupplyCategoryResponseDTO create(SupplyCategoryCreateDTO dto) {
        if (log.isInfoEnabled()) {
            log.info("Creating new supply category: {}", dto.getCode());
        }

        if (categoryRepository.existsByCode(dto.getCode())) {
            throw new DuplicateResourceException(
                    "Категорія з кодом " + dto.getCode() + " вже існує"
            );
        }

        SupplyCategory category = new SupplyCategory();
        category.setName(dto.getName());
        category.setCode(dto.getCode());
        category.setDescription(dto.getDescription());
        category.setRequiresColdStorage(dto.getRequiresColdStorage());

        SupplyCategory saved = categoryRepository.save(category);
        log.info("Supply category created with ID: {}", saved.getId());

        return toResponseDTO(saved);
    }
    @SuppressWarnings("null")
    public SupplyCategoryResponseDTO getById(Long id) {
        log.debug("Fetching supply category with ID: {}", id);

        SupplyCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Категорію з ID " + id + " не знайдено"
                ));

        return toResponseDTO(category);
    }

    public List<SupplyCategoryResponseDTO> getAll() {
        log.debug("Fetching all supply categories");

        return categoryRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    @SuppressWarnings("null")
    public SupplyCategoryResponseDTO update(Long id, SupplyCategoryCreateDTO dto) {
        log.info("Updating supply category with ID: {}", id);

        SupplyCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Категорію з ID " + id + " не знайдено"
                ));

        if (!category.getCode().equals(dto.getCode()) && categoryRepository.existsByCode(dto.getCode())) {
            throw new DuplicateResourceException(
                    "Категорія з кодом " + dto.getCode() + " вже існує"
            );
        }

        category.setName(dto.getName());
        category.setCode(dto.getCode());
        category.setDescription(dto.getDescription());
        category.setRequiresColdStorage(dto.getRequiresColdStorage());

        SupplyCategory updated = categoryRepository.save(category);
        log.info("Supply category with ID {} updated successfully", id);

        return toResponseDTO(updated);
    }

    @Transactional
    @SuppressWarnings("null")
    public void delete(Long id) {
        log.info("Deleting supply category with ID: {}", id);

        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Категорію з ID " + id + " не знайдено"
            );
        }

        categoryRepository.deleteById(id);
        log.info("Supply category with ID {} deleted successfully", id);
    }

    private SupplyCategoryResponseDTO toResponseDTO(SupplyCategory entity) {
        SupplyCategoryResponseDTO dto = new SupplyCategoryResponseDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setCode(entity.getCode());
        dto.setDescription(entity.getDescription());
        dto.setRequiresColdStorage(entity.getRequiresColdStorage());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }
}
