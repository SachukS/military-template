package ua.edu.viti.military.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ua.edu.viti.military.dto.response.PersonnelResponseDTO;
import ua.edu.viti.military.entity.Personnel;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersonnelMapper {

    @Mapping(source = "unit.id", target = "unitId")
    @Mapping(source = "unit.name", target = "unitName")
    PersonnelResponseDTO toResponseDTO(Personnel entity);

    List<PersonnelResponseDTO> toResponseDTOList(List<Personnel> entities);
}
