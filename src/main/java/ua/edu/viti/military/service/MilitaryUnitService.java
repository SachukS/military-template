package ua.edu.viti.military.service;

import ua.edu.viti.military.dto.MilitaryUnitDto;
import ua.edu.viti.military.exception.ResourceNotFoundException;
import ua.edu.viti.military.mapper.MilitaryUnitMapper;
import ua.edu.viti.military.model.entity.MilitaryUnit;
import ua.edu.viti.military.model.entity.UnitType;
import ua.edu.viti.military.repository.MilitaryUnitRepository;
import ua.edu.viti.military.repository.UnitTypeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for MilitaryUnit entity operations.
 */
@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class MilitaryUnitService {
    private final MilitaryUnitRepository militaryUnitRepository;
    private final UnitTypeRepository unitTypeRepository;
    private final MilitaryUnitMapper militaryUnitMapper;

    /**
     * Get all military units.
     */
    public List<MilitaryUnitDto> getAll() {
        return militaryUnitRepository.findAll().stream()
                .map(militaryUnitMapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Get military unit by ID.
     */
    public MilitaryUnitDto getById(Long id) {
        MilitaryUnit unit = militaryUnitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Military unit with ID " + id + " not found"));
        return militaryUnitMapper.toDto(unit);
    }

    /**
     * Get military units by unit type.
     */
    public List<MilitaryUnitDto> getByUnitType(Long unitTypeId) {
        unitTypeRepository.findById(unitTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("Unit type with ID " + unitTypeId + " not found"));

        return militaryUnitRepository.findByUnitTypeId(unitTypeId).stream()
                .map(militaryUnitMapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Create a new military unit.
     */
    public MilitaryUnitDto create(MilitaryUnitDto dto) {
        UnitType unitType = unitTypeRepository.findById(dto.getUnitTypeId())
                .orElseThrow(() -> new ResourceNotFoundException("Unit type with ID " + dto.getUnitTypeId() + " not found"));

        MilitaryUnit unit = new MilitaryUnit();
        unit.setName(dto.getName());
        unit.setCode(dto.getCode());
        unit.setUnitType(unitType);
        unit.setLocation(dto.getLocation());
        unit.setStrength(dto.getStrength());
        unit.setCurrentStrength(0);

        MilitaryUnit saved = militaryUnitRepository.save(unit);
        log.info("Created new military unit: {} of type {}", saved.getName(), unitType.getName());
        return militaryUnitMapper.toDto(saved);
    }

    /**
     * Update existing military unit.
     */
    public MilitaryUnitDto update(Long id, MilitaryUnitDto dto) {
        MilitaryUnit unit = militaryUnitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Military unit with ID " + id + " not found"));

        if (dto.getUnitTypeId() != null && !unit.getUnitType().getId().equals(dto.getUnitTypeId())) {
            UnitType unitType = unitTypeRepository.findById(dto.getUnitTypeId())
                    .orElseThrow(() -> new ResourceNotFoundException("Unit type with ID " + dto.getUnitTypeId() + " not found"));
            unit.setUnitType(unitType);
        }

        if (dto.getName() != null) {
            unit.setName(dto.getName());
        }
        if (dto.getCode() != null) {
            unit.setCode(dto.getCode());
        }
        if (dto.getLocation() != null) {
            unit.setLocation(dto.getLocation());
        }
        if (dto.getStrength() != null) {
            unit.setStrength(dto.getStrength());
        }

        MilitaryUnit updated = militaryUnitRepository.save(unit);
        log.info("Updated military unit: {}", updated.getName());
        return militaryUnitMapper.toDto(updated);
    }

    /**
     * Delete military unit by ID.
     */
    public void delete(Long id) {
        MilitaryUnit unit = militaryUnitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Military unit with ID " + id + " not found"));

        militaryUnitRepository.deleteById(id);
        log.info("Deleted military unit with ID: {}", id);
    }

    /**
     * Search military units by name.
     */
    public List<MilitaryUnitDto> searchByName(String keyword) {
        return militaryUnitRepository.searchByName(keyword).stream()
                .map(militaryUnitMapper::toDto)
                .collect(Collectors.toList());
    }
}
