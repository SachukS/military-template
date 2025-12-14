package ua.edu.viti.military.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.request.WarehouseCreateDTO;
import ua.edu.viti.military.dto.request.WarehouseUpdateDTO;
import ua.edu.viti.military.dto.response.WarehouseResponseDTO;
import ua.edu.viti.military.entity.Warehouse;
import ua.edu.viti.military.exception.DuplicateResourceException;
import ua.edu.viti.military.exception.ResourceNotFoundException;
import ua.edu.viti.military.repository.WarehouseRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;

    // =======================================================================
    // CREATE
    // =======================================================================

    @Transactional
    public WarehouseResponseDTO create(WarehouseCreateDTO dto) {

        if (warehouseRepository.existsByCode(dto.getCode())) {
            throw new DuplicateResourceException("Склад із кодом " + dto.getCode() + " вже існує");
        }

        Warehouse warehouse = Warehouse.builder()
                .name(dto.getName())
                .code(dto.getCode())
                .address(dto.getAddress())
                .capacity(dto.getCapacity())
                .currentOccupancy(0) // новий склад завжди пустий
                .hasRefrigeration(dto.getHasRefrigeration())
                .build();

        warehouseRepository.save(warehouse);
        return toResponseDTO(warehouse);
    }

    // =======================================================================
    // GET ONE
    // =======================================================================

    @Transactional(readOnly = true)
    public WarehouseResponseDTO getById(Long id) {
        Warehouse w = warehouseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Склад не знайдено"));
        return toResponseDTO(w);
    }

    @Transactional(readOnly = true)
    public WarehouseResponseDTO getByCode(String code) {
        Warehouse w = warehouseRepository.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Склад з кодом " + code + " не знайдено"));
        return toResponseDTO(w);
    }

    // =======================================================================
    // GET ALL
    // =======================================================================

    @Transactional(readOnly = true)
    public List<WarehouseResponseDTO> getAll() {
        return warehouseRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    // =======================================================================
    // FILTERS
    // =======================================================================

    @Transactional(readOnly = true)
    public List<WarehouseResponseDTO> getAllWithRefrigeration(boolean hasFridge) {
        return warehouseRepository.findByHasRefrigeration(hasFridge)
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    // =======================================================================
    // UPDATE
    // =======================================================================

    @Transactional
    public WarehouseResponseDTO update(Long id, WarehouseUpdateDTO dto) {
        Warehouse w = warehouseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Склад не знайдено"));

        if (dto.getName() != null) w.setName(dto.getName());

        if (dto.getCode() != null) {
            // Перевірка унікальності коду
            if (warehouseRepository.existsByCode(dto.getCode()) && !w.getCode().equals(dto.getCode())) {
                throw new DuplicateResourceException("Код складу " + dto.getCode() + " вже зайнятий");
            }
            w.setCode(dto.getCode());
        }

        if (dto.getAddress() != null) w.setAddress(dto.getAddress());
        if (dto.getCapacity() != null) w.setCapacity(dto.getCapacity());
        if (dto.getHasRefrigeration() != null) w.setHasRefrigeration(dto.getHasRefrigeration());

        warehouseRepository.save(w);
        return toResponseDTO(w);
    }

    // =======================================================================
    // DELETE
    // =======================================================================

    @Transactional
    public void delete(Long id) {
        if (!warehouseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Склад не знайдено");
        }
        warehouseRepository.deleteById(id);
    }

    // =======================================================================
    // MAPPING
    // =======================================================================

    private WarehouseResponseDTO toResponseDTO(Warehouse w) {
        return new WarehouseResponseDTO(
                w.getId(),
                w.getName(),
                w.getCode(),
                w.getAddress(),
                w.getCapacity(),
                w.getCurrentOccupancy(),
                w.getHasRefrigeration(),
                w.getCreatedAt(),
                w.getUpdatedAt()
        );
    }
}
