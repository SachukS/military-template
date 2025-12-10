package ua.edu.viti.military.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.request.UnitTypeCreateDTO;
import ua.edu.viti.military.dto.response.UnitTypeResponseDTO;
import ua.edu.viti.military.entity.UnitType;
import ua.edu.viti.military.exception.DuplicateResourceException;
import ua.edu.viti.military.exception.ResourceNotFoundException;
import ua.edu.viti.military.repository.UnitTypeRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class UnitTypeService {

    private static final Logger log = LoggerFactory.getLogger(UnitTypeService.class);

    private final UnitTypeRepository unitTypeRepository;

    public UnitTypeService(UnitTypeRepository unitTypeRepository) {
        this.unitTypeRepository = unitTypeRepository;
    }

    @Transactional
    public UnitTypeResponseDTO create(UnitTypeCreateDTO dto) {
        log.info("Creating new unit type with code: {}", dto.getCode());

        if (unitTypeRepository.existsByCode(dto.getCode())) {
            throw new DuplicateResourceException(
                    "Тип підрозділу з кодом " + dto.getCode() + " вже існує"
            );
        }

        if (unitTypeRepository.existsByName(dto.getName())) {
            throw new DuplicateResourceException(
                    "Тип підрозділу з назвою " + dto.getName() + " вже існує"
            );
        }

        UnitType unitType = new UnitType();
        unitType.setName(dto.getName());
        unitType.setCode(dto.getCode());
        unitType.setDescription(dto.getDescription());
        unitType.setHierarchy(dto.getHierarchy());
        unitType.setTypicalSize(dto.getTypicalSize());

        UnitType saved = unitTypeRepository.save(unitType);
        log.info("Unit type created with ID: {}", saved.getId());

        return toResponseDTO(saved);
    }

    public UnitTypeResponseDTO getById(Long id) {
        log.debug("Fetching unit type with ID: {}", id);

        UnitType unitType = unitTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Тип підрозділу з ID " + id + " не знайдено"
                ));

        return toResponseDTO(unitType);
    }

    public List<UnitTypeResponseDTO> getAll() {
        log.debug("Fetching all unit types");

        return unitTypeRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public UnitTypeResponseDTO update(Long id, UnitTypeCreateDTO dto) {
        log.info("Updating unit type with ID: {}", id);

        UnitType unitType = unitTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Тип підрозділу з ID " + id + " не знайдено"
                ));

        if (dto.getName() != null && !dto.getName().equals(unitType.getName())) {
            if (unitTypeRepository.existsByName(dto.getName())) {
                throw new DuplicateResourceException(
                        "Тип підрозділу з назвою " + dto.getName() + " вже існує"
                );
            }
            unitType.setName(dto.getName());
        }

        if (dto.getCode() != null && !dto.getCode().equals(unitType.getCode())) {
            if (unitTypeRepository.existsByCode(dto.getCode())) {
                throw new DuplicateResourceException(
                        "Тип підрозділу з кодом " + dto.getCode() + " вже існує"
                );
            }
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
        log.info("Unit type with ID {} updated successfully", id);

        return toResponseDTO(updated);
    }

    @Transactional
    public void delete(Long id) {
        log.info("Deleting unit type with ID: {}", id);

        if (!unitTypeRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Тип підрозділу з ID " + id + " не знайдено"
            );
        }

        unitTypeRepository.deleteById(id);
        log.info("Unit type with ID {} deleted successfully", id);
    }

    private UnitTypeResponseDTO toResponseDTO(UnitType entity) {
        UnitTypeResponseDTO dto = new UnitTypeResponseDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setCode(entity.getCode());
        dto.setDescription(entity.getDescription());
        dto.setHierarchy(entity.getHierarchy());
        dto.setTypicalSize(entity.getTypicalSize());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }
}
