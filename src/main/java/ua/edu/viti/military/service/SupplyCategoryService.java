package ua.edu.viti.military.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import ua.edu.viti.military.dto.request.SupplyCategoryCreateDTO;
import ua.edu.viti.military.dto.request.SupplyCategoryUpdateDTO;
import ua.edu.viti.military.dto.response.SupplyCategoryResponseDTO;
import ua.edu.viti.military.entity.SupplyCategories;
import ua.edu.viti.military.exception.DuplicateResourceException;
import ua.edu.viti.military.exception.ResourceNotFoundException;
import ua.edu.viti.military.repository.SupplyCategoryRepository;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class SupplyCategoryService {

    private final SupplyCategoryRepository categoryRepository;

    // ============================================================
    // CREATE
    // ============================================================
    @Transactional
    @CacheEvict(value = "categories", key = "'all'")
    public SupplyCategoryResponseDTO create(SupplyCategoryCreateDTO dto) {

        log.info("Creating new supply category: name={}, code={}", dto.getName(), dto.getCode());

        // Перевірка унікальності
        if (categoryRepository.existsByName(dto.getName())) {
            throw new DuplicateResourceException(
                    "Категорія з назвою '" + dto.getName() + "' вже існує"
            );
        }


        if (categoryRepository.existsByCode(dto.getCode())) {
            throw new DuplicateResourceException(
                    "Категорія з кодом '" + dto.getCode() + "' вже існує"
            );
        }

        // Створення сутності
        SupplyCategories category = SupplyCategories.builder()
                .name(dto.getName())
                .code(dto.getCode())
                .description(dto.getDescription())
                .requiresColdStorage(dto.getRequiresColdStorage())
                .build();

        SupplyCategories saved = categoryRepository.save(category);

        log.info("Category created successfully with ID: {}", saved.getId());

        return toResponseDTO(saved);
    }

    // ============================================================
    // READ ONE
    // ============================================================
    @Cacheable(value = "categories", key = "#id")
    public SupplyCategoryResponseDTO getById(Long id) {
        log.debug("Fetching category with ID {}", id);

        SupplyCategories category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Категорію з ID " + id + " не знайдено")
                );

        return toResponseDTO(category);
    }

    // ============================================================
    // READ ALL
    // ============================================================
    @Cacheable(value = "categories", key = "'all'")
    public List<SupplyCategoryResponseDTO> getAll() {
        log.debug("Fetching all supply categories");

        return categoryRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    // ============================================================
    // UPDATE
    // ============================================================
    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "categories", key = "#id"),
            @CacheEvict(value = "categories", key = "'all'")
    })
    public SupplyCategoryResponseDTO update(Long id, SupplyCategoryUpdateDTO dto) {

        log.info("Updating supply category with ID {}", id);

        SupplyCategories category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Категорію з ID " + id + " не знайдено")
                );

        // Оновлення лише переданих не-null полів
        if (dto.getName() != null) {

            // Перевірити унікальність, якщо змінюється назва
            if (!category.getName().equals(dto.getName())
                    && categoryRepository.existsByName(dto.getName())) {

                throw new DuplicateResourceException(
                        "Категорія з назвою '" + dto.getName() + "' вже існує"
                );
            }

            category.setName(dto.getName());
        }

        if (dto.getCode() != null) {

            // Перевірити унікальність, якщо змінюється код
            if (!category.getCode().equals(dto.getCode())
                    && categoryRepository.existsByCode(dto.getCode())) {

                throw new DuplicateResourceException(
                        "Категорія з кодом '" + dto.getCode() + "' вже існує"
                );
            }

            category.setCode(dto.getCode());
        }

        if (dto.getDescription() != null) {
            category.setDescription(dto.getDescription());
        }

        if (dto.getRequiresColdStorage() != null) {
            category.setRequiresColdStorage(dto.getRequiresColdStorage());
        }

        SupplyCategories updated = categoryRepository.save(category);

        log.info("Category with ID {} updated successfully", id);

        return toResponseDTO(updated);
    }

    // ============================================================
    // DELETE
    // ============================================================
    @Transactional
    @CacheEvict(value = "categories", allEntries = true)
    public void delete(Long id) {

        log.info("Deleting supply category with ID {}", id);

        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Категорію з ID " + id + " не знайдено");
        }

        categoryRepository.deleteById(id);

        log.info("Category with ID {} deleted successfully", id);
    }

    // ============================================================
    // Mapping
    // ============================================================
    private SupplyCategoryResponseDTO toResponseDTO(SupplyCategories entity) {
        return new SupplyCategoryResponseDTO(
                entity.getId(),
                entity.getName(),
                entity.getCode(),
                entity.getDescription(),
                entity.getRequiresColdStorage(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
