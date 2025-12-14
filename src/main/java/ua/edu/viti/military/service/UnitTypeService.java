package ua.edu.viti.military.service;

import ua.edu.viti.military.dto.UnitTypeDto;
import ua.edu.viti.military.exception.ResourceAlreadyExistsException;
import ua.edu.viti.military.exception.ResourceNotFoundException;
import ua.edu.viti.military.mapper.UnitTypeMapper;
import ua.edu.viti.military.model.entity.UnitType;
import ua.edu.viti.military.repository.UnitTypeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for UnitType entity operations.
 */
@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class UnitTypeService {
    private final UnitTypeRepository unitTypeRepository;
    private final UnitTypeMapper unitTypeMapper;

    /**
     * Get all unit types.
     */
    @Cacheable(value = "unitTypes")
    public List<UnitTypeDto> getAll() {
        return unitTypeRepository.findAll().stream()
                .map(unitTypeMapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Get unit type by ID.
     */
    @Cacheable(value = "unitType", key = "#id")
    public UnitTypeDto getById(Long id) {
        UnitType unitType = unitTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Unit type with ID " + id + " not found"));
        return unitTypeMapper.toDto(unitType);
    }

    /**
     * Get unit type by code.
     */
    public UnitTypeDto getByCode(String code) {
        UnitType unitType = unitTypeRepository.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Unit type with code '" + code + "' not found"));
        return unitTypeMapper.toDto(unitType);
    }

    /**
     * Create a new unit type.
     */
    @CacheEvict(value = "unitTypes", allEntries = true)
    public UnitTypeDto create(UnitTypeDto dto) {
        unitTypeRepository.findByCode(dto.getCode())
                .ifPresent(u -> {
                    throw new ResourceAlreadyExistsException("Unit type with code '" + dto.getCode() + "' already exists");
                });

        UnitType unitType = unitTypeMapper.toEntity(dto);
        UnitType saved = unitTypeRepository.save(unitType);
        log.info("Created new unit type: {} ({})", saved.getName(), saved.getCode());
        return unitTypeMapper.toDto(saved);
    }

    /**
     * Update existing unit type.
     */
    @CacheEvict(value = {"unitTypes", "unitType"}, allEntries = true)
    public UnitTypeDto update(Long id, UnitTypeDto dto) {
        UnitType unitType = unitTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Unit type with ID " + id + " not found"));

        // Check if code is being changed and if new code is unique
        if (!unitType.getCode().equals(dto.getCode())) {
            unitTypeRepository.findByCode(dto.getCode())
                    .ifPresent(u -> {
                        throw new ResourceAlreadyExistsException("Unit type with code '" + dto.getCode() + "' already exists");
                    });
        }

        if (dto.getName() != null) {
            unitType.setName(dto.getName());
        }
        if (dto.getCode() != null) {
            unitType.setCode(dto.getCode());
        }
        if (dto.getDescription() != null) {
            unitType.setDescription(dto.getDescription());
        }
        if (dto.getHierarchy() != null) {
            unitType.setHierarchy(dto.getHierarchy());
        }
        if (dto.getTypicalSize() != null) {
            unitType.setTypicalSize(dto.getTypicalSize());
        }

        UnitType updated = unitTypeRepository.save(unitType);
        log.info("Updated unit type: {}", updated.getName());
        return unitTypeMapper.toDto(updated);
    }

    /**
     * Delete unit type by ID.
     */
    @CacheEvict(value = {"unitTypes", "unitType"}, allEntries = true)
    public void delete(Long id) {
        UnitType unitType = unitTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Unit type with ID " + id + " not found"));

        unitTypeRepository.deleteById(id);
        log.info("Deleted unit type with ID: {}", id);
    }

    /**
     * Search unit types by name.
     */
    public List<UnitTypeDto> searchByName(String keyword) {
        return unitTypeRepository.findByNameContainingIgnoreCase(keyword).stream()
                .map(unitTypeMapper::toDto)
                .collect(Collectors.toList());
    }
}
