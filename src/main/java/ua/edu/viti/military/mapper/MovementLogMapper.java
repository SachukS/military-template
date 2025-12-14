package ua.edu.viti.military.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ua.edu.viti.military.dto.MovementLogDto;
import ua.edu.viti.military.model.entity.MovementLog;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MovementLogMapper {

    @Mapping(target = "personnelId", source = "personnel.id")
    @Mapping(target = "personnelName",
            expression = "java(entity.getPersonnel() != null ? entity.getPersonnel().getLastName() + \" \" + entity.getPersonnel().getFirstName() : null)")
    @Mapping(target = "fromUnitId", source = "fromUnit.id")
    @Mapping(target = "fromUnitName", source = "fromUnit.name")
    @Mapping(target = "toUnitId", source = "toUnit.id")
    @Mapping(target = "toUnitName", source = "toUnit.name")
    MovementLogDto toDto(MovementLog entity);

    @Mapping(target = "personnel", ignore = true)
    @Mapping(target = "fromUnit", ignore = true)
    @Mapping(target = "toUnit", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    MovementLog toEntity(MovementLogDto dto);
}
