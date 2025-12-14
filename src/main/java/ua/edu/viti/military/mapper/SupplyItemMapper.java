package ua.edu.viti.military.mapper;

import org.mapstruct.*;
import ua.edu.viti.military.dto.request.SupplyItemCreateDTO;
import ua.edu.viti.military.dto.request.SupplyItemUpdateDTO;
import ua.edu.viti.military.dto.response.SupplyItemResponseDTO;
import ua.edu.viti.military.entity.SupplyItem;
import java.util.List;

@Mapper(componentModel = "spring", uses = {SupplyCategoryMapper.class})
public interface SupplyItemMapper {
    @Mapping(source = "category", target = "category")
    @Mapping(source = "warehouse.id", target = "warehouseId")
    @Mapping(source = "warehouse.name", target = "warehouseName")
    SupplyItemResponseDTO toResponseDTO(SupplyItem entity);

    List<SupplyItemResponseDTO> toResponseDTOList(List<SupplyItem> entities);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "warehouse", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    SupplyItem toEntity(SupplyItemCreateDTO dto);

    @Mapping(target = "id", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(SupplyItemUpdateDTO dto, @MappingTarget SupplyItem entity);
}
