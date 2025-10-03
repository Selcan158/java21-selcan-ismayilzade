package az.developia.ecommers_Selcan.controller;

import az.developia.ecommers_Selcan.dto.ProductDTO;
import az.developia.ecommers_Selcan.entity.ProductEntity;
import az.developia.ecommers_Selcan.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

      @PostMapping
    public ProductEntity addProduct(@Valid @RequestBody ProductDTO dto) {
        return productService.addProduct(dto);
    }

      @PostMapping("/multi")
    public List<ProductEntity> addMultipleProducts(@Valid @RequestBody List<ProductDTO> dtos) {
        List<ProductEntity> saved = new ArrayList<>();
        for (ProductDTO dto : dtos) {
            saved.add(productService.addProduct(dto));
        }
        return saved;
    }

     @GetMapping
    public List<ProductEntity> getAllProducts() {
        return productService.getAllProducts();
    }

     @GetMapping("/search")
    public List<ProductEntity> searchProducts(@RequestParam String name) {
        return productService.searchProducts(name);
    }

    @PutMapping("/{id}")
    public ProductEntity updateProduct(@PathVariable Long id, @Valid @RequestBody ProductDTO dto) {
        return productService.updateProduct(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}
