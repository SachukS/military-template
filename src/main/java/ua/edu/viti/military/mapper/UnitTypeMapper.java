package ua.edu.viti.military.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ua.edu.viti.military.dto.UnitTypeDto;
import ua.edu.viti.military.model.entity.UnitType;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UnitTypeMapper {

    UnitTypeDto toDto(UnitType entity);

    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    UnitType toEntity(UnitTypeDto dto);
}
