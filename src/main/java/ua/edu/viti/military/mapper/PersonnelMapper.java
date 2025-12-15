package ua.edu.viti.military.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ua.edu.viti.military.dto.request.PersonnelCreateDTO;
import ua.edu.viti.military.dto.response.PersonnelResponseDTO;
import ua.edu.viti.military.entity.Personnel;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersonnelMapper {

    @Mapping(target = "fullName", expression = "java(entity.getFirstName() + \" \" + entity.getLastName())")
    PersonnelResponseDTO toResponseDTO(Personnel entity);

    List<PersonnelResponseDTO> toResponseDTOList(List<Personnel> entities);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Personnel toEntity(PersonnelCreateDTO dto);
}
