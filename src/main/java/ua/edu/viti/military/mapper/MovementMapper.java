package ua.edu.viti.military.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ua.edu.viti.military.dto.response.MovementResponseDTO;
import ua.edu.viti.military.entity.MovementLog;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MovementMapper {
    @Mapping(source = "id", target = "id")
    @Mapping(source = "entityType", target = "entityType")
    @Mapping(source = "entityId", target = "entityId")
    @Mapping(source = "operationType", target = "type")
    @Mapping(source = "quantity", target = "quantity")
    @Mapping(source = "notes", target = "notes")
    @Mapping(source = "performedBy", target = "performedBy")
    @Mapping(source = "performedAt", target = "performedAt")
    MovementResponseDTO toResponseDTO(MovementLog entity);

    List<MovementResponseDTO> toResponseDTOList(List<MovementLog> entities);
}
