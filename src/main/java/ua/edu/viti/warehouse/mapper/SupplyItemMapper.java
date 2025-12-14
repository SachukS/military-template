package ua.edu.viti.warehouse.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ua.edu.viti.warehouse.dto.request.SupplyItemCreateDTO;
import ua.edu.viti.warehouse.dto.request.SupplyItemUpdateDTO;
import ua.edu.viti.warehouse.dto.response.SupplyItemResponseDTO;
import ua.edu.viti.warehouse.entity.SupplyItem;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = SupplyCategoryMapper.class)
public interface SupplyItemMapper {

    @Mapping(target = "category", source = "category")
    @Mapping(target = "warehouseId", ignore = true)
    @Mapping(target = "warehouseName", source = "warehouse.name")
    SupplyItemResponseDTO toDTO(SupplyItem entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "warehouse", ignore = true)
    @Mapping(target = "minimumStock", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    SupplyItem toEntity(SupplyItemCreateDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "batchNumber", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "warehouse", ignore = true)
    @Mapping(target = "unit", ignore = true)
    @Mapping(target = "minimumStock", ignore = true)
    @Mapping(target = "hazardClass", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    SupplyItem toEntity(SupplyItemUpdateDTO dto);

    List<SupplyItemResponseDTO> toDTOList(List<SupplyItem> entities);

    List<SupplyItem> toEntityList(List<SupplyItemResponseDTO> dtos);
}
