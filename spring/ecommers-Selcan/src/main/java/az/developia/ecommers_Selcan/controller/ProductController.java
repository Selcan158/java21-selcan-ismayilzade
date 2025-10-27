package az.developia.ecommers_Selcan.controller;

import az.developia.ecommers_Selcan.dto.ProductDTO;
import az.developia.ecommers_Selcan.entity.ProductEntity;
import az.developia.ecommers_Selcan.mapper.EcommersMapper;
import az.developia.ecommers_Selcan.response.ContractResponse;
import az.developia.ecommers_Selcan.response.ProductResponse;
import az.developia.ecommers_Selcan.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    public ProductController(ProductService productService) { this.productService = productService; }

    @PostMapping
    public ContractResponse<ProductResponse> addProduct(@Valid @RequestBody ProductDTO dto) {
        ProductEntity entity = productService.addProduct(dto);
        ProductResponse response = EcommersMapper.toResponse(entity);
        return ContractResponse.success("Product added successfully", response);
    }

    @GetMapping
    public ContractResponse<List<ProductResponse>> getAllProducts() {
        List<ProductResponse> responses = productService.getAllProducts().stream()
                .map(EcommersMapper::toResponse)
                .collect(Collectors.toList());
        return ContractResponse.success("All products retrieved successfully", responses);
    }

    @GetMapping("/search")
    public ContractResponse<List<ProductResponse>> searchProducts(@RequestParam String name) {
        List<ProductResponse> responses = productService.searchProducts(name).stream()
                .map(EcommersMapper::toResponse)
                .collect(Collectors.toList());
        return ContractResponse.success("Search completed", responses);
    }

    @PutMapping("/{id}")
    public ContractResponse<ProductResponse> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductDTO dto) {
        ProductEntity entity = productService.updateProduct(id, dto);
        ProductResponse response = EcommersMapper.toResponse(entity);
        return ContractResponse.success("Product updated successfully", response);
    }

     @DeleteMapping("/{id}")
    public ContractResponse<String> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ContractResponse.success("Product deleted successfully", "Deleted ID: " + id);
    }
}
