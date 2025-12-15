package ua.edu.viti.military.mapper;

import org.mapstruct.Mapper;
import ua.edu.viti.military.dto.response.UnitTypeResponseDTO;
import ua.edu.viti.military.entity.UnitType;

@Mapper(componentModel = "spring")
public interface UnitTypeMapper {
    UnitTypeResponseDTO toResponseDTO(UnitType entity);
}
