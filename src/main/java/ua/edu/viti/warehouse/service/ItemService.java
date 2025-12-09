package ua.edu.viti.warehouse.service;

import ua.edu.viti.warehouse.dto.request.ItemCreateRequest;
import ua.edu.viti.warehouse.dto.request.ItemUpdateRequest;
import ua.edu.viti.warehouse.dto.response.ItemResponse;

import java.util.List;

public interface ItemService {
    ItemResponse create(ItemCreateRequest request);
    ItemResponse getById(Long id);
    List<ItemResponse> getAll();
    ItemResponse update(Long id, ItemUpdateRequest request);
    void delete(Long id);
}
