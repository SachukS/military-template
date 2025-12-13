package ua.edu.viti.military.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ua.edu.viti.military.dto.MilitaryUnitDto;
import ua.edu.viti.military.model.entity.MilitaryUnit;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MilitaryUnitMapper {

    @Mapping(target = "unitTypeId", source = "unitType.id")
    @Mapping(target = "unitTypeName", source = "unitType.name")
    MilitaryUnitDto toDto(MilitaryUnit entity);

    @Mapping(target = "unitType", ignore = true)
    @Mapping(target = "parentUnit", ignore = true)
    @Mapping(target = "commander", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "formationDate", ignore = true)
    MilitaryUnit toEntity(MilitaryUnitDto dto);
}
