package ua.edu.viti.military.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ua.edu.viti.military.dto.response.MilitaryUnitResponseDTO;
import ua.edu.viti.military.entity.MilitaryUnit;

@Mapper(componentModel = "spring", uses = {UnitTypeMapper.class})
public interface MilitaryUnitMapper {

    @Mapping(source = "parentUnit.id", target = "parentUnitId")
    @Mapping(source = "parentUnit.name", target = "parentUnitName")
    @Mapping(source = "commander.id", target = "commanderId")
    @Mapping(source = "commander.lastName", target = "commanderName")
    MilitaryUnitResponseDTO toResponseDTO(MilitaryUnit entity);
}
