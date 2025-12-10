package ua.edu.viti.military.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.request.PersonnelCreateDTO;
import ua.edu.viti.military.dto.request.PersonnelUpdateDTO;
import ua.edu.viti.military.dto.response.PersonnelResponseDTO;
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
@Transactional(readOnly = true)
public class PersonnelService {

    private static final Logger log = LoggerFactory.getLogger(PersonnelService.class);

    private final PersonnelRepository personnelRepository;
    private final MilitaryUnitRepository militaryUnitRepository;

    public PersonnelService(PersonnelRepository personnelRepository,
                            MilitaryUnitRepository militaryUnitRepository) {
        this.personnelRepository = personnelRepository;
        this.militaryUnitRepository = militaryUnitRepository;
    }

    @Transactional
    public PersonnelResponseDTO create(PersonnelCreateDTO dto) {
        log.info("Creating new personnel with military ID: {}", dto.getMilitaryId());

        if (personnelRepository.existsByMilitaryId(dto.getMilitaryId())) {
            throw new DuplicateResourceException(
                    "Персонал з військовим ID " + dto.getMilitaryId() + " вже існує"
            );
        }

        validateContractDates(dto.getContractStartDate(), dto.getContractEndDate());

        MilitaryUnit unit = null;
        if (dto.getUnitId() != null) {
            unit = militaryUnitRepository.findById(dto.getUnitId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Підрозділ з ID " + dto.getUnitId() + " не знайдено"
                    ));
        }

        Personnel personnel = new Personnel();
        personnel.setMilitaryId(dto.getMilitaryId());
        personnel.setFirstName(dto.getFirstName());
        personnel.setLastName(dto.getLastName());
        personnel.setMiddleName(dto.getMiddleName());
        personnel.setRank(dto.getRank());
        personnel.setSpecialization(dto.getSpecialization());
        personnel.setUnit(unit);
        personnel.setContractStartDate(dto.getContractStartDate());
        personnel.setContractEndDate(dto.getContractEndDate());
        personnel.setSecurityClearance(dto.getSecurityClearance());
        personnel.setMedicalCategory(dto.getMedicalCategory());
        personnel.setPhoneNumber(dto.getPhoneNumber());
        personnel.setEmail(dto.getEmail());

        Personnel saved = personnelRepository.save(personnel);
        log.info("Personnel created with ID: {}", saved.getId());

        return toResponseDTO(saved);
    }

    public PersonnelResponseDTO getById(Long id) {
        log.debug("Fetching personnel with ID: {}", id);

        Personnel personnel = personnelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Персонал з ID " + id + " не знайдено"
                ));

        return toResponseDTO(personnel);
    }

    public PersonnelResponseDTO getByMilitaryId(String militaryId) {
        log.debug("Fetching personnel with military ID: {}", militaryId);

        Personnel personnel = personnelRepository.findByMilitaryId(militaryId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Персонал з військовим ID " + militaryId + " не знайдено"
                ));

        return toResponseDTO(personnel);
    }

    public List<PersonnelResponseDTO> getAll(Long unitId, Rank rank, SecurityClearance clearance) {
        log.debug("Fetching all personnel with unitId: {}, rank: {}, clearance: {}", unitId, rank, clearance);

        List<Personnel> personnelList;

        if (unitId != null) {
            personnelList = personnelRepository.findByUnitId(unitId);
        } else if (rank != null) {
            personnelList = personnelRepository.findByRank(rank);
        } else if (clearance != null) {
            personnelList = personnelRepository.findBySecurityClearance(clearance);
        } else {
            personnelList = personnelRepository.findAll();
        }

        return personnelList.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public List<PersonnelResponseDTO> findContractsExpiringSoon(int days) {
        log.debug("Fetching personnel with contracts expiring in {} days", days);

        LocalDate thresholdDate = LocalDate.now().plusDays(days);

        return personnelRepository.findByContractEndDateBefore(thresholdDate)
                .stream()
                .filter(p -> p.getContractEndDate().isAfter(LocalDate.now()))
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public List<PersonnelResponseDTO> findBySpecialization(String keyword) {
        log.debug("Fetching personnel with specialization containing: {}", keyword);

        return personnelRepository.findBySpecializationContaining(keyword)
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public PersonnelResponseDTO update(Long id, PersonnelUpdateDTO dto) {
        log.info("Updating personnel with ID: {}", id);

        Personnel personnel = personnelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Персонал з ID " + id + " не знайдено"
                ));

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
        if (dto.getUnitId() != null) {
            MilitaryUnit unit = militaryUnitRepository.findById(dto.getUnitId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Підрозділ з ID " + dto.getUnitId() + " не знайдено"
                    ));
            personnel.setUnit(unit);
        }
        if (dto.getContractEndDate() != null) {
            if (dto.getContractEndDate().isBefore(personnel.getContractStartDate())) {
                throw new BusinessLogicException(
                        "Дата закінчення контракту не може бути раніше дати початку"
                );
            }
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
        log.info("Personnel with ID {} updated successfully", id);

        return toResponseDTO(updated);
    }

    @Transactional
    public void delete(Long id) {
        log.info("Deleting personnel with ID: {}", id);

        if (!personnelRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Персонал з ID " + id + " не знайдено"
            );
        }

        personnelRepository.deleteById(id);
        log.info("Personnel with ID {} deleted successfully", id);
    }

    private void validateContractDates(LocalDate startDate, LocalDate endDate) {
        if (endDate.isBefore(startDate)) {
            throw new BusinessLogicException(
                    "Дата закінчення контракту не може бути раніше дати початку"
            );
        }
        if (endDate.isBefore(LocalDate.now())) {
            throw new BusinessLogicException(
                    "Не можна створити персонал з минулою датою закінчення контракту"
            );
        }
    }

    private PersonnelResponseDTO toResponseDTO(Personnel entity) {
        PersonnelResponseDTO dto = new PersonnelResponseDTO();
        dto.setId(entity.getId());
        dto.setMilitaryId(entity.getMilitaryId());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setMiddleName(entity.getMiddleName());
        dto.setRank(entity.getRank());
        dto.setSpecialization(entity.getSpecialization());

        if (entity.getUnit() != null) {
            dto.setUnitId(entity.getUnit().getId());
            dto.setUnitName(entity.getUnit().getName());
        }

        dto.setContractStartDate(entity.getContractStartDate());
        dto.setContractEndDate(entity.getContractEndDate());
        dto.setSecurityClearance(entity.getSecurityClearance());
        dto.setMedicalCategory(entity.getMedicalCategory());
        dto.setPhoneNumber(entity.getPhoneNumber());
        dto.setEmail(entity.getEmail());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        return dto;
    }
}
