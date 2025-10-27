package az.developia.ecommers_Selcan.mapper;

import az.developia.ecommers_Selcan.dto.ProductDTO;
import az.developia.ecommers_Selcan.entity.ProductEntity;
import az.developia.ecommers_Selcan.response.ProductResponse;

public class EcommersMapper {

    public static ProductEntity toEntity(ProductDTO dto) {
        ProductEntity e = new ProductEntity();
        e.setName(dto.getName());
        e.setPrice(dto.getPrice());
        e.setQuantity(dto.getQuantity());
        return e;
    }

    public static ProductResponse toResponse(ProductEntity e) {
        return new ProductResponse(e.getId(), e.getName(), e.getPrice(), e.getQuantity());
    }
}
