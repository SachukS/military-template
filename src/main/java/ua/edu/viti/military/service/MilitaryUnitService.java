package ua.edu.viti.military.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ua.edu.viti.military.dto.request.MilitaryUnitCreateDTO;
import ua.edu.viti.military.dto.request.MilitaryUnitUpdateDTO;
import ua.edu.viti.military.dto.response.MilitaryUnitResponseDTO;
import ua.edu.viti.military.dto.response.UnitTypeResponseDTO;
import ua.edu.viti.military.entity.MilitaryUnit;
import ua.edu.viti.military.entity.Personnel;
import ua.edu.viti.military.entity.UnitType;
import ua.edu.viti.military.exception.DuplicateResourceException;
import ua.edu.viti.military.exception.ResourceNotFoundException;
import ua.edu.viti.military.repository.MilitaryUnitRepository;
import ua.edu.viti.military.repository.PersonnelRepository;
import ua.edu.viti.military.repository.UnitTypeRepository;

@Service
@Transactional(readOnly = true)
public class MilitaryUnitService {

    private static final Logger log = LoggerFactory.getLogger(MilitaryUnitService.class);

    private final MilitaryUnitRepository militaryUnitRepository;
    private final UnitTypeRepository unitTypeRepository;
    private final PersonnelRepository personnelRepository;

    public MilitaryUnitService(MilitaryUnitRepository militaryUnitRepository,
                               UnitTypeRepository unitTypeRepository,
                               PersonnelRepository personnelRepository) {
        this.militaryUnitRepository = militaryUnitRepository;
        this.unitTypeRepository = unitTypeRepository;
        this.personnelRepository = personnelRepository;
    }

    @Transactional
    public MilitaryUnitResponseDTO create(MilitaryUnitCreateDTO dto) {
        log.info("Creating new military unit with code: {}", dto.getCode());

        if (militaryUnitRepository.existsByCode(dto.getCode())) {
            throw new DuplicateResourceException(
                    "Підрозділ з кодом " + dto.getCode() + " вже існує"
            );
        }

        UnitType unitType = unitTypeRepository.findById(dto.getUnitTypeId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Тип підрозділу з ID " + dto.getUnitTypeId() + " не знайдено"
                ));

        MilitaryUnit parentUnit = null;
        if (dto.getParentUnitId() != null) {
            parentUnit = militaryUnitRepository.findById(dto.getParentUnitId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Батьківський підрозділ з ID " + dto.getParentUnitId() + " не знайдено"
                    ));
        }

        Personnel commander = null;
        if (dto.getCommanderId() != null) {
            commander = personnelRepository.findById(dto.getCommanderId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Командира з ID " + dto.getCommanderId() + " не знайдено"
                    ));
        }

        MilitaryUnit unit = new MilitaryUnit();
        unit.setName(dto.getName());
        unit.setCode(dto.getCode());
        unit.setUnitType(unitType);
        unit.setParentUnit(parentUnit);
        unit.setCommander(commander);
        unit.setLocation(dto.getLocation());
        unit.setFormationDate(dto.getFormationDate());
        unit.setStrength(dto.getStrength());
        Integer currentStrength = dto.getCurrentStrength();
        unit.setCurrentStrength(currentStrength != null ? currentStrength : 0);

        MilitaryUnit saved = militaryUnitRepository.save(unit);
        log.info("Military unit created with ID: {}", saved.getId());

        return toResponseDTO(saved);
    }

    public MilitaryUnitResponseDTO getById(Long id) {
        log.debug("Fetching military unit with ID: {}", id);

        MilitaryUnit unit = militaryUnitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Підрозділ з ID " + id + " не знайдено"
                ));

        return toResponseDTO(unit);
    }

    public List<MilitaryUnitResponseDTO> getAll(Long unitTypeId, Long parentUnitId) {
        log.debug("Fetching all military units with unitTypeId: {}, parentUnitId: {}", unitTypeId, parentUnitId);

        List<MilitaryUnit> units;

        if (unitTypeId != null && parentUnitId != null) {
            units = militaryUnitRepository.findByUnitTypeId(unitTypeId)
                    .stream()
                    .filter(u -> u.getParentUnit() != null && u.getParentUnit().getId().equals(parentUnitId))
                    .collect(Collectors.toList());
        } else if (unitTypeId != null) {
            units = militaryUnitRepository.findByUnitTypeId(unitTypeId);
        } else if (parentUnitId != null) {
            units = militaryUnitRepository.findByParentUnitId(parentUnitId);
        } else {
            units = militaryUnitRepository.findAll();
        }

        return units.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public List<MilitaryUnitResponseDTO> getTopLevelUnits() {
        log.debug("Fetching top level military units");

        return militaryUnitRepository.findTopLevelUnits()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public MilitaryUnitResponseDTO update(Long id, MilitaryUnitUpdateDTO dto) {
        log.info("Updating military unit with ID: {}", id);

        MilitaryUnit unit = militaryUnitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Підрозділ з ID " + id + " не знайдено"
                ));

        if (dto.getName() != null) {
            unit.setName(dto.getName());
        }
        if (dto.getParentUnitId() != null) {
            MilitaryUnit parentUnit = militaryUnitRepository.findById(dto.getParentUnitId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Батьківський підрозділ з ID " + dto.getParentUnitId() + " не знайдено"
                    ));
            unit.setParentUnit(parentUnit);
        }
        if (dto.getCommanderId() != null) {
            Personnel commander = personnelRepository.findById(dto.getCommanderId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Командира з ID " + dto.getCommanderId() + " не знайдено"
                    ));
            unit.setCommander(commander);
        }
        if (dto.getLocation() != null) {
            unit.setLocation(dto.getLocation());
        }
        if (dto.getFormationDate() != null) {
            unit.setFormationDate(dto.getFormationDate());
        }
        if (dto.getStrength() != null) {
            unit.setStrength(dto.getStrength());
        }
        if (dto.getCurrentStrength() != null) {
            unit.setCurrentStrength(dto.getCurrentStrength());
        }

        MilitaryUnit updated = militaryUnitRepository.save(unit);
        log.info("Military unit with ID {} updated successfully", id);

        return toResponseDTO(updated);
    }

    @Transactional
    public void delete(Long id) {
        log.info("Deleting military unit with ID: {}", id);

        if (!militaryUnitRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Підрозділ з ID " + id + " не знайдено"
            );
        }

        militaryUnitRepository.deleteById(id);
        log.info("Military unit with ID {} deleted successfully", id);
    }

    private MilitaryUnitResponseDTO toResponseDTO(MilitaryUnit entity) {
        MilitaryUnitResponseDTO dto = new MilitaryUnitResponseDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setCode(entity.getCode());
        dto.setUnitType(toUnitTypeDTO(entity.getUnitType()));

        if (entity.getParentUnit() != null) {
            dto.setParentUnitId(entity.getParentUnit().getId());
            dto.setParentUnitName(entity.getParentUnit().getName());
        }

        if (entity.getCommander() != null) {
            dto.setCommanderId(entity.getCommander().getId());
            dto.setCommanderName(entity.getCommander().getLastName() + " " +
                    entity.getCommander().getFirstName() + " " +
                    (entity.getCommander().getMiddleName() != null ? entity.getCommander().getMiddleName() : ""));
        }

        dto.setLocation(entity.getLocation());
        dto.setFormationDate(entity.getFormationDate());
        dto.setStrength(entity.getStrength());
        dto.setCurrentStrength(entity.getCurrentStrength());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        return dto;
    }

    private UnitTypeResponseDTO toUnitTypeDTO(UnitType entity) {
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
