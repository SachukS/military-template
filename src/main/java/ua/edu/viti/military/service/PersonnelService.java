package ua.edu.viti.military.service;

import ua.edu.viti.military.dto.PersonnelDto;
import ua.edu.viti.military.exception.BusinessRuleException;
import ua.edu.viti.military.exception.ResourceNotFoundException;
import ua.edu.viti.military.model.entity.MilitaryUnit;
import ua.edu.viti.military.model.entity.Personnel;
import ua.edu.viti.military.repository.MilitaryUnitRepository;
import ua.edu.viti.military.repository.PersonnelRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for Personnel entity operations.
 * Contains business logic for military personnel management.
 */
@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class PersonnelService {
    private final PersonnelRepository personnelRepository;
    private final MilitaryUnitRepository militaryUnitRepository;

    /**
     * Get all personnel.
     */
    public List<PersonnelDto> getAll() {
        return personnelRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Get personnel by ID.
     */
    public PersonnelDto getById(Long id) {
        Personnel personnel = personnelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Personnel with ID " + id + " not found"));
        return convertToDto(personnel);
    }

    /**
     * Get all personnel in a military unit.
     */
    public List<PersonnelDto> getByMilitaryUnit(Long unitId) {
        militaryUnitRepository.findById(unitId)
                .orElseThrow(() -> new ResourceNotFoundException("Military unit with ID " + unitId + " not found"));

        return personnelRepository.findByMilitaryUnitId(unitId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Get all personnel with specific rank.
     */
    public List<PersonnelDto> getByRank(String rank) {
        return personnelRepository.findByRank(rank).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Create new personnel with validation.
     */
    public PersonnelDto create(PersonnelDto dto) {
        // Check if military ID is unique
        personnelRepository.findByMilitaryId(dto.getMilitaryId())
                .ifPresent(p -> {
                    throw new BusinessRuleException("Personnel with military ID '" + dto.getMilitaryId() + "' already exists");
                });

        // Validate military unit exists if provided
        MilitaryUnit unit = null;
        if (dto.getMilitaryUnitId() != null) {
            unit = militaryUnitRepository.findById(dto.getMilitaryUnitId())
                    .orElseThrow(() -> new ResourceNotFoundException("Military unit with ID " + dto.getMilitaryUnitId() + " not found"));
        }

        // Validate contract date
        if (dto.getContractEndDate().isBefore(LocalDate.now())) {
            throw new BusinessRuleException("Contract end date cannot be in the past");
        }

        Personnel personnel = new Personnel();
        personnel.setMilitaryId(dto.getMilitaryId());
        personnel.setFirstName(dto.getFirstName());
        personnel.setLastName(dto.getLastName());
        personnel.setMiddleName(dto.getMiddleName());
        personnel.setRank(dto.getRank());
        personnel.setSpecialization(dto.getSpecialization());
        personnel.setContractStartDate(dto.getContractStartDate());
        personnel.setContractEndDate(dto.getContractEndDate());
        personnel.setSecurityClearance(dto.getSecurityClearance());
        personnel.setMedicalCategory(dto.getMedicalCategory());
        personnel.setPhoneNumber(dto.getPhoneNumber());
        personnel.setEmail(dto.getEmail());
        personnel.setMilitaryUnit(unit);

        Personnel saved = personnelRepository.save(personnel);
        log.info("Created new personnel: {} {} (ID: {})", saved.getFirstName(), saved.getLastName(), saved.getMilitaryId());
        return convertToDto(saved);
    }

    /**
     * Update existing personnel.
     */
    public PersonnelDto update(Long id, PersonnelDto dto) {
        Personnel personnel = personnelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Personnel with ID " + id + " not found"));

        // Check if military ID is being changed and if new ID is unique
        if (!personnel.getMilitaryId().equals(dto.getMilitaryId())) {
            personnelRepository.findByMilitaryId(dto.getMilitaryId())
                    .ifPresent(p -> {
                        throw new BusinessRuleException("Personnel with military ID '" + dto.getMilitaryId() + "' already exists");
                    });
        }

        // Validate military unit exists if changed
        if (dto.getMilitaryUnitId() != null && (personnel.getMilitaryUnit() == null || !personnel.getMilitaryUnit().getId().equals(dto.getMilitaryUnitId()))) {
            MilitaryUnit unit = militaryUnitRepository.findById(dto.getMilitaryUnitId())
                    .orElseThrow(() -> new ResourceNotFoundException("Military unit with ID " + dto.getMilitaryUnitId() + " not found"));
            personnel.setMilitaryUnit(unit);
        }

        if (dto.getMilitaryId() != null) {
            personnel.setMilitaryId(dto.getMilitaryId());
        }
        if (dto.getFirstName() != null) {
            personnel.setFirstName(dto.getFirstName());
        }
        if (dto.getLastName() != null) {
            personnel.setLastName(dto.getLastName());
        }
        if (dto.getMiddleName() != null) {
            personnel.setMiddleName(dto.getMiddleName());
        }
        if (dto.getRank() != null) {
            personnel.setRank(dto.getRank());
        }
        if (dto.getSpecialization() != null) {
            personnel.setSpecialization(dto.getSpecialization());
        }
        if (dto.getContractStartDate() != null) {
            personnel.setContractStartDate(dto.getContractStartDate());
        }
        if (dto.getContractEndDate() != null) {
            personnel.setContractEndDate(dto.getContractEndDate());
        }
        if (dto.getSecurityClearance() != null) {
            personnel.setSecurityClearance(dto.getSecurityClearance());
        }
        if (dto.getMedicalCategory() != null) {
            personnel.setMedicalCategory(dto.getMedicalCategory());
        }
        if (dto.getPhoneNumber() != null) {
            personnel.setPhoneNumber(dto.getPhoneNumber());
        }
        if (dto.getEmail() != null) {
            personnel.setEmail(dto.getEmail());
        }

        Personnel updated = personnelRepository.save(personnel);
        log.info("Updated personnel: {} {}", updated.getFirstName(), updated.getLastName());
        return convertToDto(updated);
    }

    /**
     * Delete personnel by ID.
     */
    public void delete(Long id) {
        Personnel personnel = personnelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Personnel with ID " + id + " not found"));
        personnelRepository.deleteById(id);
        log.info("Deleted personnel with ID: {}", id);
    }

    /**
     * Search personnel by name.
     */
    public List<PersonnelDto> searchByName(String firstName, String lastName) {
        return personnelRepository.findByFirstNameContainingOrLastNameContainingIgnoreCase(firstName, lastName).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Convert entity to DTO.
     */
    private PersonnelDto convertToDto(Personnel personnel) {
        return new PersonnelDto(
                personnel.getId(),
                personnel.getMilitaryId(),
                personnel.getFirstName(),
                personnel.getLastName(),
                personnel.getMiddleName(),
                personnel.getRank(),
                personnel.getSpecialization(),
                personnel.getContractStartDate(),
                personnel.getContractEndDate(),
                personnel.getSecurityClearance(),
                personnel.getMedicalCategory(),
                personnel.getPhoneNumber(),
                personnel.getEmail(),
                personnel.getMilitaryUnit() != null ? personnel.getMilitaryUnit().getId() : null,
                personnel.getMilitaryUnit() != null ? personnel.getMilitaryUnit().getName() : null
        );
    }
}
