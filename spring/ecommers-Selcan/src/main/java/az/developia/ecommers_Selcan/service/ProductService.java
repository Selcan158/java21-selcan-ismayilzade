package az.developia.ecommers_Selcan.service;

import az.developia.ecommers_Selcan.dto.ProductDTO;
import az.developia.ecommers_Selcan.entity.ProductEntity;
import az.developia.ecommers_Selcan.repository.ProductRepository;
import az.developia.ecommers_Selcan.mapper.EcommersMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductEntity addProduct(ProductDTO dto) {
        ProductEntity e = EcommersMapper.toEntity(dto);
        return productRepository.save(e);
    }

    public List<ProductEntity> getAllProducts() {
        return productRepository.findAll();
    }

    public List<ProductEntity> searchProducts(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    public ProductEntity updateProduct(Long id, ProductDTO dto) {
        ProductEntity p = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        p.setName(dto.getName());
        p.setPrice(dto.getPrice());
        p.setQuantity(dto.getQuantity());
        return productRepository.save(p);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
