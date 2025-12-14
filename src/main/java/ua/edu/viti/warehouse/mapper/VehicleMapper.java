package ua.edu.viti.warehouse.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;
import ua.edu.viti.warehouse.dto.request.VehicleCreateDTO;
import ua.edu.viti.warehouse.dto.request.VehicleUpdateDTO;
import ua.edu.viti.warehouse.dto.response.VehicleResponseDTO;
import ua.edu.viti.warehouse.entity.Vehicle;

import java.util.List;

@Mapper(componentModel = "spring", uses = {VehicleCategoryMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface VehicleMapper {
    VehicleMapper INSTANCE = Mappers.getMapper(VehicleMapper.class);

    VehicleResponseDTO toResponseDTO(Vehicle vehicle);

    List<VehicleResponseDTO> toResponseDTOList(List<Vehicle> vehicles);

    Vehicle toEntity(VehicleCreateDTO createDTO);

    void updateEntityFromDTO(VehicleUpdateDTO updateDTO, @MappingTarget Vehicle entity);
}
