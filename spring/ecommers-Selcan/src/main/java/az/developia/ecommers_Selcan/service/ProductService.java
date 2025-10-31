package az.developia.ecommers_Selcan.service;

import java.util.List;

import az.developia.ecommers_Selcan.dto.ProductDTO;
import az.developia.ecommers_Selcan.response.ProductResponse;

public interface ProductService {
    ProductResponse add(ProductDTO dto, String adminUsername);
    List<ProductResponse> findAll(String adminUsername);                
    List<ProductResponse> searchForAdmin(String name, String adminUsername);
    List<ProductResponse> searchForCustomer(String name);               
    void delete(Long id, String adminUsername);
    ProductResponse update(Long id, ProductDTO dto, String adminUsername);
}
