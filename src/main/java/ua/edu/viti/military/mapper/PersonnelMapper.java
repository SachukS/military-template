package ua.edu.viti.military.mapper;

import org.mapstruct.Mapper;
import ua.edu.viti.military.dto.response.PersonnelResponse;
import ua.edu.viti.military.entity.Personnel;

@Mapper(componentModel = "spring")
public interface PersonnelMapper {
    
    PersonnelResponse toResponse(Personnel personnel);
}
