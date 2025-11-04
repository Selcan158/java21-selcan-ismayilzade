package az.developia.ecommers_Selcan.service;

import java.util.List;

import az.developia.ecommers_Selcan.dto.ProductDTO;
import az.developia.ecommers_Selcan.response.ProductResponse;

public interface ProductService {
    ProductResponse add(ProductDTO dto );
    List<ProductResponse> findAll( );                
    List<ProductResponse> searchForAdmin(String name, String adminUsername);
    List<ProductResponse> searchForCustomer(String name);               
    void delete(Long id );
    ProductResponse update(Long id, ProductDTO dto, String adminUsername);
}
