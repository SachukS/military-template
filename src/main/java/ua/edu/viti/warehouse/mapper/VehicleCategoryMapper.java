package ua.edu.viti.warehouse.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;
import ua.edu.viti.warehouse.dto.request.VehicleCategoryCreateDTO;
import ua.edu.viti.warehouse.dto.response.VehicleCategoryResponseDTO;
import ua.edu.viti.warehouse.entity.VehicleCategory;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface VehicleCategoryMapper {
    VehicleCategoryMapper INSTANCE = Mappers.getMapper(VehicleCategoryMapper.class);

    VehicleCategoryResponseDTO toResponseDTO(VehicleCategory vehicleCategory);

    List<VehicleCategoryResponseDTO> toResponseDTOList(List<VehicleCategory> categories);

    VehicleCategory toEntity(VehicleCategoryCreateDTO createDTO);
}
