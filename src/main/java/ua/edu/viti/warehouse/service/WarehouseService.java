package ua.edu.viti.warehouse.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.warehouse.dto.request.WarehouseCreateDTO;
import ua.edu.viti.warehouse.dto.request.WarehouseUpdateDTO;
import ua.edu.viti.warehouse.dto.response.WarehouseResponseDTO;
import ua.edu.viti.warehouse.entity.Warehouse;
import ua.edu.viti.warehouse.exception.DuplicateResourceException;
import ua.edu.viti.warehouse.exception.ResourceNotFoundException;
import ua.edu.viti.warehouse.repository.WarehouseRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;

    @Transactional
    public WarehouseResponseDTO create(WarehouseCreateDTO dto) {
        log.info("Creating new warehouse: {}", dto.getCode());

        if (warehouseRepository.existsByCode(dto.getCode())) {
            throw new DuplicateResourceException(
                    "Склад з кодом " + dto.getCode() + " вже існує"
            );
        }

        Warehouse warehouse = new Warehouse();
        warehouse.setName(dto.getName());
        warehouse.setCode(dto.getCode());
        warehouse.setAddress(dto.getAddress());
        warehouse.setCapacity(dto.getCapacity());
        warehouse.setCurrentOccupancy(dto.getCurrentOccupancy());
        warehouse.setHasRefrigeration(dto.getHasRefrigeration());

        Warehouse saved = warehouseRepository.save(warehouse);
        log.info("Warehouse created with ID: {}", saved.getId());

        return toResponseDTO(saved);
    }

    @SuppressWarnings("null")
    public WarehouseResponseDTO getById(Long id) {
        log.debug("Fetching warehouse with ID: {}", id);

        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Склад з ID " + id + " не знайдено"
                ));

        return toResponseDTO(warehouse);
    }

    public List<WarehouseResponseDTO> getAll() {
        log.debug("Fetching all warehouses");

        return warehouseRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    @SuppressWarnings("null")
    public WarehouseResponseDTO update(Long id, WarehouseUpdateDTO dto) {
        log.info("Updating warehouse with ID: {}", id);

        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Склад з ID " + id + " не знайдено"
                ));

        if (dto.getName() != null) {
            warehouse.setName(dto.getName());
        }
        if (dto.getAddress() != null) {
            warehouse.setAddress(dto.getAddress());
        }
        if (dto.getCapacity() != null) {
            warehouse.setCapacity(dto.getCapacity());
        }
        if (dto.getCurrentOccupancy() != null) {
            warehouse.setCurrentOccupancy(dto.getCurrentOccupancy());
        }
        if (dto.getHasRefrigeration() != null) {
            warehouse.setHasRefrigeration(dto.getHasRefrigeration());
        }

        Warehouse updated = warehouseRepository.save(warehouse);
        log.info("Warehouse with ID {} updated successfully", id);

        return toResponseDTO(updated);
    }

    @Transactional
    @SuppressWarnings("null")
    public void delete(Long id) {
        log.info("Deleting warehouse with ID: {}", id);

        if (!warehouseRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Склад з ID " + id + " не знайдено"
            );
        }

        warehouseRepository.deleteById(id);
        log.info("Warehouse with ID {} deleted successfully", id);
    }

    private WarehouseResponseDTO toResponseDTO(Warehouse entity) {
        WarehouseResponseDTO dto = new WarehouseResponseDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setCode(entity.getCode());
        dto.setAddress(entity.getAddress());
        dto.setCapacity(entity.getCapacity());
        dto.setCurrentOccupancy(entity.getCurrentOccupancy());
        dto.setHasRefrigeration(entity.getHasRefrigeration());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }
}
