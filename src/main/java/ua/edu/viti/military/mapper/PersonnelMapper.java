package ua.edu.viti.military.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ua.edu.viti.military.dto.PersonnelDto;
import ua.edu.viti.military.model.entity.Personnel;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PersonnelMapper {

    @Mapping(target = "militaryUnitId", source = "militaryUnit.id")
    @Mapping(target = "militaryUnitName", source = "militaryUnit.name")
    PersonnelDto toDto(Personnel entity);

    @Mapping(target = "militaryUnit", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Personnel toEntity(PersonnelDto dto);
}
