package ua.edu.viti.military.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.request.PersonnelCreateDTO;
import ua.edu.viti.military.dto.response.PersonnelResponseDTO;
import ua.edu.viti.military.entity.Personnel;
import ua.edu.viti.military.repository.PersonnelRepository;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PersonnelService {

    private final PersonnelRepository repository;

    @Transactional
    public PersonnelResponseDTO create(PersonnelCreateDTO dto) {
        // Перевірка на дублікат
        if (repository.existsByMilitaryId(dto.getMilitaryId())) {
            throw new RuntimeException("Військовий з таким ID вже існує");
        }

        Personnel p = new Personnel();
        p.setMilitaryId(dto.getMilitaryId());
        p.setFirstName(dto.getFirstName());
        p.setLastName(dto.getLastName());
        p.setRank(dto.getRank());
        p.setContractEndDate(dto.getContractEndDate());

        return toDTO(repository.save(p));
    }

    public List<PersonnelResponseDTO> getAll() {
        return repository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    private PersonnelResponseDTO toDTO(Personnel p) {
        PersonnelResponseDTO dto = new PersonnelResponseDTO();
        dto.setId(p.getId());
        dto.setFullName(p.getLastName() + " " + p.getFirstName());
        dto.setRank(p.getRank());
        dto.setContractEndDate(p.getContractEndDate());
        return dto;
    }
}