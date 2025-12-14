package ua.edu.viti.warehouse.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ua.edu.viti.warehouse.dto.request.SupplyCategoryCreateDTO;
import ua.edu.viti.warehouse.dto.response.SupplyCategoryResponseDTO;
import ua.edu.viti.warehouse.entity.SupplyCategory;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface SupplyCategoryMapper {

    SupplyCategoryResponseDTO toDTO(SupplyCategory entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    SupplyCategory toEntity(SupplyCategoryCreateDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    SupplyCategory toEntity(SupplyCategoryResponseDTO dto);

    List<SupplyCategoryResponseDTO> toDTOList(List<SupplyCategory> entities);

    List<SupplyCategory> toEntityList(List<SupplyCategoryResponseDTO> dtos);
}
