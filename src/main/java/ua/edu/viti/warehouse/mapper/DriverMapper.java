package ua.edu.viti.warehouse.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;
import ua.edu.viti.warehouse.dto.request.DriverCreateDTO;
import ua.edu.viti.warehouse.dto.request.DriverUpdateDTO;
import ua.edu.viti.warehouse.dto.response.DriverResponseDTO;
import ua.edu.viti.warehouse.entity.Driver;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DriverMapper {
    DriverMapper INSTANCE = Mappers.getMapper(DriverMapper.class);

    DriverResponseDTO toResponseDTO(Driver driver);

    List<DriverResponseDTO> toResponseDTOList(List<Driver> drivers);

    Driver toEntity(DriverCreateDTO createDTO);

    void updateEntityFromDTO(DriverUpdateDTO updateDTO, @MappingTarget Driver entity);
}
