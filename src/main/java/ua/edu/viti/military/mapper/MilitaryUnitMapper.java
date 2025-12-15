package ua.edu.viti.military.mapper;

import org.mapstruct.Mapper;
import ua.edu.viti.military.dto.response.MilitaryUnitResponse;
import ua.edu.viti.military.entity.MilitaryUnit;

@Mapper(componentModel = "spring")
public interface MilitaryUnitMapper {
    
    MilitaryUnitResponse toResponse(MilitaryUnit militaryUnit);
}
