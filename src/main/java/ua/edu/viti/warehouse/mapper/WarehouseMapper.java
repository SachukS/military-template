package ua.edu.viti.warehouse.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ua.edu.viti.warehouse.dto.request.WarehouseCreateDTO;
import ua.edu.viti.warehouse.dto.request.WarehouseUpdateDTO;
import ua.edu.viti.warehouse.dto.response.WarehouseResponseDTO;
import ua.edu.viti.warehouse.entity.Warehouse;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface WarehouseMapper {

    WarehouseResponseDTO toDTO(Warehouse entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Warehouse toEntity(WarehouseCreateDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "code", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Warehouse toEntity(WarehouseUpdateDTO dto);

    List<WarehouseResponseDTO> toDTOList(List<Warehouse> entities);

    List<Warehouse> toEntityList(List<WarehouseResponseDTO> dtos);
}
