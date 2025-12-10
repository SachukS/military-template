package ua.edu.viti.military.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.request.MilitaryUnitRequest;
import ua.edu.viti.military.dto.response.MilitaryUnitResponse;
import ua.edu.viti.military.dto.response.UnitTypeResponse;
import ua.edu.viti.military.entity.MilitaryUnit;
import ua.edu.viti.military.entity.Personnel;
import ua.edu.viti.military.entity.UnitType;
import ua.edu.viti.military.exception.BusinessLogicException;
import ua.edu.viti.military.exception.DuplicateResourceException;
import ua.edu.viti.military.exception.ResourceNotFoundException;
import ua.edu.viti.military.repository.MilitaryUnitRepository;
import ua.edu.viti.military.repository.PersonnelRepository;
import ua.edu.viti.military.repository.UnitTypeRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class MilitaryUnitService {

    private final MilitaryUnitRepository militaryUnitRepository;
    private final UnitTypeRepository unitTypeRepository;
    private final PersonnelRepository personnelRepository;

    // === CREATE ===
    public MilitaryUnitResponse create(MilitaryUnitRequest request) {
        log.debug("Створення нового підрозділу: {}", request.getName());

        // Перевірка унікальності коду
        if (militaryUnitRepository.existsByCode(request.getCode())) {
            throw new DuplicateResourceException("Підрозділ", "код", request.getCode());
        }

        // Отримання типу підрозділу
        UnitType unitType = unitTypeRepository.findById(request.getUnitTypeId())
                .orElseThrow(() -> new ResourceNotFoundException("Тип підрозділу", "ID", request.getUnitTypeId()));

        MilitaryUnit militaryUnit = new MilitaryUnit();
        militaryUnit.setName(request.getName());
        militaryUnit.setCode(request.getCode());
        militaryUnit.setUnitType(unitType);
        militaryUnit.setLocation(request.getLocation());
        militaryUnit.setFormationDate(request.getFormationDate());
        militaryUnit.setStrength(request.getStrength());
        militaryUnit.setCurrentStrength(request.getCurrentStrength() != null ? request.getCurrentStrength() : 0);

        // Встановлення батьківського підрозділу
        if (request.getParentUnitId() != null) {
            MilitaryUnit parentUnit = militaryUnitRepository.findById(request.getParentUnitId())
                    .orElseThrow(() -> new ResourceNotFoundException("Батьківський підрозділ", "ID", request.getParentUnitId()));
            militaryUnit.setParentUnit(parentUnit);
        }

        // Встановлення командира
        if (request.getCommanderId() != null) {
            Personnel commander = personnelRepository.findById(request.getCommanderId())
                    .orElseThrow(() -> new ResourceNotFoundException("Командир", "ID", request.getCommanderId()));
            militaryUnit.setCommander(commander);
        }

        MilitaryUnit saved = militaryUnitRepository.save(militaryUnit);
        log.info("Створено підрозділ з ID: {}", saved.getId());
        return mapToResponse(saved);
    }

    // === READ ALL ===
    @Transactional(readOnly = true)
    public List<MilitaryUnitResponse> findAll() {
        log.debug("Отримання всіх підрозділів");
        return militaryUnitRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // === READ BY ID ===
    @Transactional(readOnly = true)
    public MilitaryUnitResponse findById(Long id) {
        log.debug("Пошук підрозділу за ID: {}", id);
        MilitaryUnit unit = getMilitaryUnitOrThrow(id);
        return mapToResponse(unit);
    }

    // === READ BY CODE ===
    @Transactional(readOnly = true)
    public MilitaryUnitResponse findByCode(String code) {
        log.debug("Пошук підрозділу за кодом: {}", code);
        MilitaryUnit unit = militaryUnitRepository.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Підрозділ", "код", code));
        return mapToResponse(unit);
    }

    // === READ BY UNIT TYPE ===
    @Transactional(readOnly = true)
    public List<MilitaryUnitResponse> findByUnitTypeId(Long unitTypeId) {
        log.debug("Пошук підрозділів за типом: {}", unitTypeId);
        return militaryUnitRepository.findByUnitTypeId(unitTypeId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // === READ ROOT UNITS ===
    @Transactional(readOnly = true)
    public List<MilitaryUnitResponse> findRootUnits() {
        log.debug("Отримання кореневих підрозділів");
        return militaryUnitRepository.findByParentUnitIsNull()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // === READ CHILD UNITS ===
    @Transactional(readOnly = true)
    public List<MilitaryUnitResponse> findChildUnits(Long parentUnitId) {
        log.debug("Отримання дочірніх підрозділів для: {}", parentUnitId);
        return militaryUnitRepository.findByParentUnitId(parentUnitId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // === UPDATE ===
    public MilitaryUnitResponse update(Long id, MilitaryUnitRequest request) {
        log.debug("Оновлення підрозділу з ID: {}", id);
        
        MilitaryUnit existing = getMilitaryUnitOrThrow(id);

        // Перевірка унікальності коду
        if (!existing.getCode().equals(request.getCode()) && 
                militaryUnitRepository.existsByCode(request.getCode())) {
            throw new DuplicateResourceException("Підрозділ", "код", request.getCode());
        }

        // Оновлення типу підрозділу
        UnitType unitType = unitTypeRepository.findById(request.getUnitTypeId())
                .orElseThrow(() -> new ResourceNotFoundException("Тип підрозділу", "ID", request.getUnitTypeId()));

        existing.setName(request.getName());
        existing.setCode(request.getCode());
        existing.setUnitType(unitType);
        existing.setLocation(request.getLocation());
        existing.setFormationDate(request.getFormationDate());
        existing.setStrength(request.getStrength());
        existing.setCurrentStrength(request.getCurrentStrength());

        // Оновлення батьківського підрозділу
        if (request.getParentUnitId() != null) {
            if (request.getParentUnitId().equals(id)) {
                throw new BusinessLogicException("Підрозділ не може бути батьківським для самого себе");
            }
            MilitaryUnit parentUnit = militaryUnitRepository.findById(request.getParentUnitId())
                    .orElseThrow(() -> new ResourceNotFoundException("Батьківський підрозділ", "ID", request.getParentUnitId()));
            existing.setParentUnit(parentUnit);
        } else {
            existing.setParentUnit(null);
        }

        // Оновлення командира
        if (request.getCommanderId() != null) {
            Personnel commander = personnelRepository.findById(request.getCommanderId())
                    .orElseThrow(() -> new ResourceNotFoundException("Командир", "ID", request.getCommanderId()));
            existing.setCommander(commander);
        } else {
            existing.setCommander(null);
        }

        MilitaryUnit updated = militaryUnitRepository.save(existing);
        log.info("Оновлено підрозділ з ID: {}", id);
        return mapToResponse(updated);
    }

    // === DELETE ===
    public void delete(Long id) {
        log.debug("Видалення підрозділу з ID: {}", id);
        
        if (!militaryUnitRepository.existsById(id)) {
            throw new ResourceNotFoundException("Підрозділ", "ID", id);
        }
        
        // Перевірка чи є дочірні підрозділи
        List<MilitaryUnit> childUnits = militaryUnitRepository.findByParentUnitId(id);
        if (!childUnits.isEmpty()) {
            throw new BusinessLogicException("Неможливо видалити підрозділ, який має дочірні підрозділи");
        }
        
        militaryUnitRepository.deleteById(id);
        log.info("Видалено підрозділ з ID: {}", id);
    }

    // === HELPER METHODS ===
    
    private MilitaryUnit getMilitaryUnitOrThrow(Long id) {
        return militaryUnitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Підрозділ", "ID", id));
    }

    private MilitaryUnitResponse mapToResponse(MilitaryUnit entity) {
        MilitaryUnitResponse.MilitaryUnitResponseBuilder builder = MilitaryUnitResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .code(entity.getCode())
                .location(entity.getLocation())
                .formationDate(entity.getFormationDate())
                .strength(entity.getStrength())
                .currentStrength(entity.getCurrentStrength())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt());

        // Маппінг типу підрозділу
        if (entity.getUnitType() != null) {
            builder.unitType(UnitTypeResponse.builder()
                    .id(entity.getUnitType().getId())
                    .name(entity.getUnitType().getName())
                    .code(entity.getUnitType().getCode())
                    .description(entity.getUnitType().getDescription())
                    .hierarchy(entity.getUnitType().getHierarchy())
                    .typicalSize(entity.getUnitType().getTypicalSize())
                    .build());
        }

        // Маппінг батьківського підрозділу
        if (entity.getParentUnit() != null) {
            builder.parentUnit(MilitaryUnitResponse.MilitaryUnitSummary.builder()
                    .id(entity.getParentUnit().getId())
                    .name(entity.getParentUnit().getName())
                    .code(entity.getParentUnit().getCode())
                    .build());
        }

        // Маппінг командира
        if (entity.getCommander() != null) {
            Personnel commander = entity.getCommander();
            String fullName = commander.getLastName() + " " + 
                    commander.getFirstName().charAt(0) + "." +
                    (commander.getMiddleName() != null ? commander.getMiddleName().charAt(0) + "." : "");
            
            builder.commander(MilitaryUnitResponse.PersonnelSummary.builder()
                    .id(commander.getId())
                    .militaryId(commander.getMilitaryId())
                    .fullName(fullName)
                    .rank(commander.getRank().name())
                    .build());
        }

        return builder.build();
    }
}
