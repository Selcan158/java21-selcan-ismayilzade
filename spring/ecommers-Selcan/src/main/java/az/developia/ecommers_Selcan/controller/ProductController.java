package az.developia.ecommers_Selcan.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import az.developia.ecommers_Selcan.dto.ProductDTO;
import az.developia.ecommers_Selcan.response.ProductResponse;
import az.developia.ecommers_Selcan.service.ProductService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;
    public ProductController(ProductService service){ this.service = service; }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ProductResponse add(@Valid @RequestBody ProductDTO dto,
                               @RequestParam String username){
        return service.add(dto, username);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<ProductResponse> all(@RequestParam String username){
        return service.findAll(username);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/search")
    public List<ProductResponse> searchForAdmin(@RequestParam String name,
                                                @RequestParam String username){
        return service.searchForAdmin(name, username);
    }

    @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping("/search-for-customer")
    public List<ProductResponse> searchForCustomer(@RequestParam String name){
        return service.searchForCustomer(name);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, @RequestParam String username){
        service.delete(id, username);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable Long id,
                                  @Valid @RequestBody ProductDTO dto,
                                  @RequestParam String username){
        return service.update(id, dto, username);
    }
}
