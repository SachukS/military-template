package ua.edu.viti.military.mapper;

import org.mapstruct.*;
import ua.edu.viti.military.dto.request.SupplyItemCreateDTO;
import ua.edu.viti.military.dto.request.SupplyItemUpdateDTO;
import ua.edu.viti.military.dto.response.SupplyItemResponseDTO;
import ua.edu.viti.military.entity.SupplyCategories;
import ua.edu.viti.military.entity.SupplyItems;
import ua.edu.viti.military.entity.Warehouse;

import java.util.List;

@Mapper(componentModel = "spring", uses = {SupplyCategoryMapper.class})
public interface SupplyItemMapper {

    // Entity → ResponseDTO
    @Mapping(source = "category", target = "category")  // Використовує CategoryMapper
    @Mapping(source = "warehouse.id", target = "warehouseId")
    @Mapping(source = "warehouse.name", target = "warehouseName")
    SupplyItemResponseDTO toResponseDTO(SupplyItems entity);

    // List
    List<SupplyItemResponseDTO> toResponseDTOList(List<SupplyItems> entities);

    // CreateDTO → Entity (складніше - треба розв'язати categoryId)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)  // Встановимо вручну в Service
    @Mapping(target = "warehouse", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    SupplyItems toEntity(SupplyItemCreateDTO dto);

    // UpdateDTO → Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "batchNumber", ignore = true)  // Не можна змінити
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "warehouse", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(SupplyItemUpdateDTO dto, @MappingTarget SupplyItems entity);
}