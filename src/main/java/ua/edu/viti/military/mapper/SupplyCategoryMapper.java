package ua.edu.viti.military.mapper;

import org.mapstruct.*;
import ua.edu.viti.military.dto.request.SupplyCategoryCreateDTO;
import ua.edu.viti.military.dto.request.SupplyCategoryUpdateDTO;
import ua.edu.viti.military.dto.response.SupplyCategoryResponseDTO;
import ua.edu.viti.military.entity.SupplyCategory;
import java.util.List;

@Mapper(componentModel = "spring")
public interface SupplyCategoryMapper {
    SupplyCategoryResponseDTO toResponseDTO(SupplyCategory entity);
    List<SupplyCategoryResponseDTO> toResponseDTOList(List<SupplyCategory> entities);
    SupplyCategory toEntity(SupplyCategoryCreateDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(SupplyCategoryUpdateDTO dto, @MappingTarget SupplyCategory entity);
}
