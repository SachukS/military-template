package ua.edu.viti.military.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.request.PersonnelRequest;
import ua.edu.viti.military.dto.response.PersonnelResponse;
import ua.edu.viti.military.entity.MilitaryUnit;
import ua.edu.viti.military.entity.Personnel;
import ua.edu.viti.military.entity.Rank;
import ua.edu.viti.military.entity.SecurityClearance;
import ua.edu.viti.military.exception.BusinessLogicException;
import ua.edu.viti.military.exception.DuplicateResourceException;
import ua.edu.viti.military.exception.ResourceNotFoundException;
import ua.edu.viti.military.repository.MilitaryUnitRepository;
import ua.edu.viti.military.repository.PersonnelRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class PersonnelService {

    private final PersonnelRepository personnelRepository;
    private final MilitaryUnitRepository militaryUnitRepository;
    private final MovementLogService movementLogService;

    // === CREATE ===
    public PersonnelResponse create(PersonnelRequest request) {
        log.debug("Створення нового військовослужбовця: {} {}", request.getLastName(), request.getFirstName());

        // Перевірка унікальності військового ID
        if (personnelRepository.existsByMilitaryId(request.getMilitaryId())) {
            throw new DuplicateResourceException("Військовослужбовець", "військовий ID", request.getMilitaryId());
        }

        // Перевірка унікальності email
        if (request.getEmail() != null && personnelRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Військовослужбовець", "email", request.getEmail());
        }

        // Бізнес-логіка: дата закінчення контракту має бути після дати початку
        if (request.getContractEndDate().isBefore(request.getContractStartDate())) {
            throw new BusinessLogicException("Дата закінчення контракту має бути після дати початку");
        }

        Personnel personnel = mapToEntity(request);

        // Встановлення підрозділу
        if (request.getUnitId() != null) {
            MilitaryUnit unit = militaryUnitRepository.findById(request.getUnitId())
                    .orElseThrow(() -> new ResourceNotFoundException("Підрозділ", "ID", request.getUnitId()));
            personnel.setUnit(unit);
        }

        Personnel saved = personnelRepository.save(personnel);
        log.info("Створено військовослужбовця з ID: {}", saved.getId());
        
        // Логування операції
        String username = getCurrentUsername();
        movementLogService.logMovement(saved.getId(), "APPOINTED", 
                "Створення нового військовослужбовця", username);
        
        return mapToResponse(saved);
    }

    // === READ ALL ===
    @Transactional(readOnly = true)
    public List<PersonnelResponse> findAll() {
        log.debug("Отримання всіх військовослужбовців");
        return personnelRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // === READ BY ID ===
    @Transactional(readOnly = true)
    @org.springframework.cache.annotation.Cacheable(value = "personnel", key = "#id")
    public PersonnelResponse findById(Long id) {
        log.debug("Пошук військовослужбовця за ID: {}", id);
        Personnel personnel = getPersonnelOrThrow(id);
        return mapToResponse(personnel);
    }

    // === READ BY MILITARY ID ===
    @Transactional(readOnly = true)
    public PersonnelResponse findByMilitaryId(String militaryId) {
        log.debug("Пошук військовослужбовця за військовим ID: {}", militaryId);
        Personnel personnel = personnelRepository.findByMilitaryId(militaryId)
                .orElseThrow(() -> new ResourceNotFoundException("Військовослужбовець", "військовий ID", militaryId));
        return mapToResponse(personnel);
    }

    // === READ BY RANK ===
    @Transactional(readOnly = true)
    public List<PersonnelResponse> findByRank(Rank rank) {
        log.debug("Пошук військовослужбовців за званням: {}", rank);
        return personnelRepository.findByRank(rank)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // === READ BY UNIT ===
    @Transactional(readOnly = true)
    public List<PersonnelResponse> findByUnitId(Long unitId) {
        log.debug("Пошук військовослужбовців за підрозділом: {}", unitId);
        return personnelRepository.findByUnitId(unitId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // === READ BY SECURITY CLEARANCE ===
    @Transactional(readOnly = true)
    public List<PersonnelResponse> findBySecurityClearance(SecurityClearance clearance) {
        log.debug("Пошук військовослужбовців за рівнем допуску: {}", clearance);
        return personnelRepository.findBySecurityClearance(clearance)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // === READ UNASSIGNED ===
    @Transactional(readOnly = true)
    public List<PersonnelResponse> findUnassigned() {
        log.debug("Отримання непризначених військовослужбовців");
        return personnelRepository.findUnassignedPersonnel()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // === READ CONTRACT ENDING SOON ===
    @Transactional(readOnly = true)
    public List<PersonnelResponse> findContractEndingSoon(int daysAhead) {
        log.debug("Пошук військовослужбовців з контрактом, що закінчується протягом {} днів", daysAhead);
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(daysAhead);
        return personnelRepository.findByContractEndingBetween(startDate, endDate)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // === SEARCH BY LAST NAME ===
    @Transactional(readOnly = true)
    public List<PersonnelResponse> searchByLastName(String lastName) {
        log.debug("Пошук військовослужбовців за прізвищем: {}", lastName);
        return personnelRepository.findByLastNameContainingIgnoreCase(lastName)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // === UPDATE ===
    @org.springframework.cache.annotation.CacheEvict(value = "personnel", key = "#id")
    public PersonnelResponse update(Long id, PersonnelRequest request) {
        log.debug("Оновлення військовослужбовця з ID: {}", id);
        
        Personnel existing = getPersonnelOrThrow(id);

        // Перевірка унікальності військового ID
        if (!existing.getMilitaryId().equals(request.getMilitaryId()) && 
                personnelRepository.existsByMilitaryId(request.getMilitaryId())) {
            throw new DuplicateResourceException("Військовослужбовець", "військовий ID", request.getMilitaryId());
        }

        // Перевірка унікальності email
        if (request.getEmail() != null && 
                !request.getEmail().equals(existing.getEmail()) &&
                personnelRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Військовослужбовець", "email", request.getEmail());
        }

        // Бізнес-логіка
        if (request.getContractEndDate().isBefore(request.getContractStartDate())) {
            throw new BusinessLogicException("Дата закінчення контракту має бути після дати початку");
        }

        updateEntityFromRequest(existing, request);

        // Оновлення підрозділу
        if (request.getUnitId() != null) {
            MilitaryUnit unit = militaryUnitRepository.findById(request.getUnitId())
                    .orElseThrow(() -> new ResourceNotFoundException("Підрозділ", "ID", request.getUnitId()));
            existing.setUnit(unit);
        } else {
            existing.setUnit(null);
        }

        Personnel updated = personnelRepository.save(existing);
        log.info("Оновлено військовослужбовця з ID: {}", id);
        
        // Логування операції
        String username = getCurrentUsername();
        movementLogService.logMovement(id, "TRANSFERRED", 
                "Оновлення даних військовослужбовця", username);
        
        return mapToResponse(updated);
    }

    // === DELETE ===
    @org.springframework.cache.annotation.CacheEvict(value = "personnel", key = "#id")
    public void delete(Long id) {
        log.debug("Видалення військовослужбовця з ID: {}", id);
        
        if (!personnelRepository.existsById(id)) {
            throw new ResourceNotFoundException("Військовослужбовець", "ID", id);
        }
        
        // Перевірка чи є командиром якогось підрозділу
        List<MilitaryUnit> commandedUnits = militaryUnitRepository.findByCommanderId(id);
        if (!commandedUnits.isEmpty()) {
            throw new BusinessLogicException("Неможливо видалити військовослужбовця, який є командиром підрозділу");
        }
        
        // Логування операції перед видаленням
        String username = getCurrentUsername();
        movementLogService.logMovement(id, "DISCHARGED", 
                "Видалення військовослужбовця з системи", username);
        
        personnelRepository.deleteById(id);
        log.info("Видалено військовослужбовця з ID: {}", id);
    }

    // === HELPER METHODS ===
    
    private Personnel getPersonnelOrThrow(Long id) {
        return personnelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Військовослужбовець", "ID", id));
    }

    private Personnel mapToEntity(PersonnelRequest request) {
        Personnel personnel = new Personnel();
        personnel.setMilitaryId(request.getMilitaryId());
        personnel.setFirstName(request.getFirstName());
        personnel.setLastName(request.getLastName());
        personnel.setMiddleName(request.getMiddleName());
        personnel.setRank(request.getRank());
        personnel.setSpecialization(request.getSpecialization());
        personnel.setContractStartDate(request.getContractStartDate());
        personnel.setContractEndDate(request.getContractEndDate());
        personnel.setSecurityClearance(request.getSecurityClearance());
        personnel.setMedicalCategory(request.getMedicalCategory());
        personnel.setPhoneNumber(request.getPhoneNumber());
        personnel.setEmail(request.getEmail());
        return personnel;
    }

    private void updateEntityFromRequest(Personnel entity, PersonnelRequest request) {
        entity.setMilitaryId(request.getMilitaryId());
        entity.setFirstName(request.getFirstName());
        entity.setLastName(request.getLastName());
        entity.setMiddleName(request.getMiddleName());
        entity.setRank(request.getRank());
        entity.setSpecialization(request.getSpecialization());
        entity.setContractStartDate(request.getContractStartDate());
        entity.setContractEndDate(request.getContractEndDate());
        entity.setSecurityClearance(request.getSecurityClearance());
        entity.setMedicalCategory(request.getMedicalCategory());
        entity.setPhoneNumber(request.getPhoneNumber());
        entity.setEmail(request.getEmail());
    }

    private PersonnelResponse mapToResponse(Personnel entity) {
        String fullName = entity.getLastName() + " " + entity.getFirstName() +
                (entity.getMiddleName() != null ? " " + entity.getMiddleName() : "");

        PersonnelResponse.PersonnelResponseBuilder builder = PersonnelResponse.builder()
                .id(entity.getId())
                .militaryId(entity.getMilitaryId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .middleName(entity.getMiddleName())
                .fullName(fullName)
                .rank(entity.getRank())
                .specialization(entity.getSpecialization())
                .contractStartDate(entity.getContractStartDate())
                .contractEndDate(entity.getContractEndDate())
                .securityClearance(entity.getSecurityClearance())
                .medicalCategory(entity.getMedicalCategory())
                .phoneNumber(entity.getPhoneNumber())
                .email(entity.getEmail())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt());

        // Маппінг підрозділу
        if (entity.getUnit() != null) {
            builder.unit(PersonnelResponse.MilitaryUnitSummary.builder()
                    .id(entity.getUnit().getId())
                    .name(entity.getUnit().getName())
                    .code(entity.getUnit().getCode())
                    .build());
        }

        return builder.build();
    }

    /**
     * Отримує імʼя поточного користувача з Security Context
     */
    private String getCurrentUsername() {
        try {
            Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            if (principal instanceof org.springframework.security.core.userdetails.UserDetails) {
                return ((org.springframework.security.core.userdetails.UserDetails) principal).getUsername();
            }
            return principal.toString();
        } catch (Exception e) {
            log.warn("Не вдалось отримати імʼя користувача: {}", e.getMessage());
            return "SYSTEM";
        }
    }
}
