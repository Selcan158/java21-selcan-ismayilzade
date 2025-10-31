package az.developia.ecommers_Selcan.mapper;

import java.util.ArrayList;
import java.util.List;

import az.developia.ecommers_Selcan.dto.ProductDTO;
import az.developia.ecommers_Selcan.response.BasketResponse;
import az.developia.ecommers_Selcan.response.OrderResponse;
import az.developia.ecommers_Selcan.response.ProductResponse;
import az.developia.ecommers_Selcan.entity.*;

public class EcommersMapper {

    private EcommersMapper(){}

    public static ProductEntity toEntity(ProductDTO dto, UserEntity owner){
        ProductEntity e = new ProductEntity();
        e.setName(dto.getName());
        e.setPrice(dto.getPrice());
        e.setQuantity(dto.getQuantity());
        e.setUser(owner);
        return e;
    }

    public static ProductResponse toResponse(ProductEntity e){
        ProductResponse r = new ProductResponse();
        r.setId(e.getId());
        r.setName(e.getName());
        r.setPrice(e.getPrice());
        r.setQuantity(e.getQuantity());
        r.setOwnerUsername(e.getUser() != null ? e.getUser().getUsername() : null);
        return r;
    }

    public static BasketResponse toResponse(BasketEntity b){
        BasketResponse r = new BasketResponse();
        r.setId(b.getId());
        r.setProductId(b.getProduct().getId());
        r.setProductName(b.getProduct().getName());
        r.setProductPrice(b.getProduct().getPrice());
        r.setQuantity(b.getQuantity());
        return r;
    }

    public static OrderResponse toResponse(OrderEntity o){
        OrderResponse r = new OrderResponse();
        r.setId(o.getId());
        r.setRegisterDate(o.getRegisterDate());
        r.setAddress(o.getAddress());
        r.setPhone(o.getPhone());
        r.setCustomerUsername(o.getUser().getUsername());

        List<OrderResponse.OrderItem> items = new ArrayList<>();
        for (BasketEntity b : o.getItems()){
            OrderResponse.OrderItem it = new OrderResponse.OrderItem();
            it.setProductId(b.getProduct().getId());
            it.setProductName(b.getProduct().getName());
            it.setProductPrice(b.getProduct().getPrice());
            it.setQuantity(b.getQuantity());
            items.add(it);
        }
        r.setItems(items);
        return r;
    }
}
