package ua.edu.viti.military.service;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.request.SupplyCategoryCreateDTO;
import ua.edu.viti.military.dto.request.SupplyCategoryUpdateDTO;
import ua.edu.viti.military.dto.response.SupplyCategoryResponseDTO;
import ua.edu.viti.military.entity.SupplyCategory;
import ua.edu.viti.military.exception.DuplicateResourceException;
import ua.edu.viti.military.exception.ResourceNotFoundException;
import ua.edu.viti.military.mapper.SupplyCategoryMapper;
import ua.edu.viti.military.repository.SupplyCategoryRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplyCategoryService {
    private final SupplyCategoryRepository categoryRepository;
    private final SupplyCategoryMapper categoryMapper;

    @Transactional
    @CacheEvict(value = "categories", key = "'all'")
    public SupplyCategoryResponseDTO create(SupplyCategoryCreateDTO dto) {
        if (categoryRepository.existsByCode(dto.getCode())) {
            throw new DuplicateResourceException("Категорія з таким кодом вже існує");
        }
        SupplyCategory category = categoryMapper.toEntity(dto);
        return categoryMapper.toResponseDTO(categoryRepository.save(category));
    }

    @Cacheable(value = "categories", key = "'all'")
    public List<SupplyCategoryResponseDTO> getAll() {
        return categoryMapper.toResponseDTOList(categoryRepository.findAll());
    }

    public SupplyCategoryResponseDTO getById(Long id) {
        SupplyCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Категорію не знайдено"));
        return categoryMapper.toResponseDTO(category);
    }

    @Transactional
    @CacheEvict(value = "categories", key = "'all'")
    public SupplyCategoryResponseDTO update(Long id, SupplyCategoryUpdateDTO dto) {
        SupplyCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Категорію не знайдено"));
        categoryMapper.updateEntityFromDTO(dto, category);
        return categoryMapper.toResponseDTO(categoryRepository.save(category));
    }

    @Transactional
    @CacheEvict(value = "categories", key = "'all'")
    public void delete(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Категорію не знайдено");
        }
        categoryRepository.deleteById(id);
    }
}
