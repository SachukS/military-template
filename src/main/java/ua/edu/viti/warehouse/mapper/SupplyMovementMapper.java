package ua.edu.viti.warehouse.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ua.edu.viti.warehouse.dto.request.MovementRequestDTO;
import ua.edu.viti.warehouse.dto.response.SupplyMovementResponseDTO;
import ua.edu.viti.warehouse.entity.SupplyMovement;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface SupplyMovementMapper {

    @Mapping(target = "itemName", source = "item.name")
    @Mapping(target = "itemBatchNumber", source = "item.batchNumber")
    @Mapping(target = "itemId", source = "item.id")
    SupplyMovementResponseDTO toDTO(SupplyMovement entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "item", ignore = true)
    @Mapping(target = "performedBy", ignore = true)
    @Mapping(target = "performedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    SupplyMovement toEntity(MovementRequestDTO dto);

    List<SupplyMovementResponseDTO> toDTOList(List<SupplyMovement> entities);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "item", ignore = true)
    @Mapping(target = "performedBy", ignore = true)
    @Mapping(target = "performedAt", ignore = true)
    @Mapping(target = "version", ignore = true)
    List<SupplyMovement> toEntityList(List<SupplyMovementResponseDTO> dtos);
}
