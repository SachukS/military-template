package ua.edu.viti.military.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import ua.edu.viti.military.dto.request.SupplyCategoryCreateDTO;
import ua.edu.viti.military.dto.response.SupplyCategoryResponseDTO;
import ua.edu.viti.military.entity.SupplyCategories;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SupplyCategoryMapper {

    // Entity → ResponseDTO
    SupplyCategoryResponseDTO toResponseDTO(SupplyCategories entity);

    // List<Entity> → List<ResponseDTO>
    List<SupplyCategoryResponseDTO> toResponseDTOList(List<SupplyCategories> entities);

    // CreateDTO → Entity
    SupplyCategories toEntity(SupplyCategoryCreateDTO dto);

    // Оновлення існуючого Entity з DTO
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromDTO(SupplyCategoryCreateDTO dto, @MappingTarget SupplyCategories entity);
}