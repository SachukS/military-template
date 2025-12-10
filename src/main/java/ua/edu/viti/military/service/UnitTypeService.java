package ua.edu.viti.military.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.request.UnitTypeRequest;
import ua.edu.viti.military.dto.response.UnitTypeResponse;
import ua.edu.viti.military.entity.UnitType;
import ua.edu.viti.military.exception.DuplicateResourceException;
import ua.edu.viti.military.exception.ResourceNotFoundException;
import ua.edu.viti.military.repository.UnitTypeRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UnitTypeService {

    private final UnitTypeRepository unitTypeRepository;

    // === CREATE ===
    public UnitTypeResponse create(UnitTypeRequest request) {
        log.debug("Створення нового типу підрозділу: {}", request.getName());

        // Перевірка унікальності коду
        if (unitTypeRepository.existsByCode(request.getCode())) {
            throw new DuplicateResourceException("Тип підрозділу", "код", request.getCode());
        }

        // Перевірка унікальності назви
        if (unitTypeRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException("Тип підрозділу", "назва", request.getName());
        }

        UnitType unitType = mapToEntity(request);
        UnitType saved = unitTypeRepository.save(unitType);
        
        log.info("Створено тип підрозділу з ID: {}", saved.getId());
        return mapToResponse(saved);
    }

    // === READ ALL ===
    @Transactional(readOnly = true)
    public List<UnitTypeResponse> findAll() {
        log.debug("Отримання всіх типів підрозділів");
        return unitTypeRepository.findAllByOrderByHierarchyAsc()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // === READ BY ID ===
    @Transactional(readOnly = true)
    public UnitTypeResponse findById(Long id) {
        log.debug("Пошук типу підрозділу за ID: {}", id);
        UnitType unitType = getUnitTypeOrThrow(id);
        return mapToResponse(unitType);
    }

    // === READ BY CODE ===
    @Transactional(readOnly = true)
    public UnitTypeResponse findByCode(String code) {
        log.debug("Пошук типу підрозділу за кодом: {}", code);
        UnitType unitType = unitTypeRepository.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Тип підрозділу", "код", code));
        return mapToResponse(unitType);
    }

    // === READ BY HIERARCHY ===
    @Transactional(readOnly = true)
    public List<UnitTypeResponse> findByHierarchy(Integer hierarchy) {
        log.debug("Пошук типів підрозділів за рівнем ієрархії: {}", hierarchy);
        return unitTypeRepository.findByHierarchy(hierarchy)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // === UPDATE ===
    public UnitTypeResponse update(Long id, UnitTypeRequest request) {
        log.debug("Оновлення типу підрозділу з ID: {}", id);
        
        UnitType existing = getUnitTypeOrThrow(id);

        // Перевірка унікальності коду (якщо змінився)
        if (!existing.getCode().equals(request.getCode()) && 
                unitTypeRepository.existsByCode(request.getCode())) {
            throw new DuplicateResourceException("Тип підрозділу", "код", request.getCode());
        }

        // Перевірка унікальності назви (якщо змінилась)
        if (!existing.getName().equals(request.getName()) && 
                unitTypeRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException("Тип підрозділу", "назва", request.getName());
        }

        updateEntityFromRequest(existing, request);
        UnitType updated = unitTypeRepository.save(existing);
        
        log.info("Оновлено тип підрозділу з ID: {}", id);
        return mapToResponse(updated);
    }

    // === DELETE ===
    public void delete(Long id) {
        log.debug("Видалення типу підрозділу з ID: {}", id);
        
        if (!unitTypeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Тип підрозділу", "ID", id);
        }
        
        unitTypeRepository.deleteById(id);
        log.info("Видалено тип підрозділу з ID: {}", id);
    }

    // === HELPER METHODS ===
    
    private UnitType getUnitTypeOrThrow(Long id) {
        return unitTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Тип підрозділу", "ID", id));
    }

    private UnitType mapToEntity(UnitTypeRequest request) {
        UnitType unitType = new UnitType();
        unitType.setName(request.getName());
        unitType.setCode(request.getCode());
        unitType.setDescription(request.getDescription());
        unitType.setHierarchy(request.getHierarchy());
        unitType.setTypicalSize(request.getTypicalSize());
        return unitType;
    }

    private void updateEntityFromRequest(UnitType entity, UnitTypeRequest request) {
        entity.setName(request.getName());
        entity.setCode(request.getCode());
        entity.setDescription(request.getDescription());
        entity.setHierarchy(request.getHierarchy());
        entity.setTypicalSize(request.getTypicalSize());
    }

    private UnitTypeResponse mapToResponse(UnitType entity) {
        return UnitTypeResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .code(entity.getCode())
                .description(entity.getDescription())
                .hierarchy(entity.getHierarchy())
                .typicalSize(entity.getTypicalSize())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
