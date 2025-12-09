package ua.edu.viti.warehouse.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ItemResponse {
    private Long id;
    private String sku;
    private String name;
    private Integer quantity;
    private String location;
}
