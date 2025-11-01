package az.developia.ecommers_Selcan.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import az.developia.ecommers_Selcan.dto.ProductDTO;
import az.developia.ecommers_Selcan.entity.ProductEntity;
import az.developia.ecommers_Selcan.entity.UserEntity;
import az.developia.ecommers_Selcan.mapper.EcommersMapper;
import az.developia.ecommers_Selcan.repository.ProductRepository;
import az.developia.ecommers_Selcan.repository.UserRepository;
import az.developia.ecommers_Selcan.response.ProductResponse;
import az.developia.ecommers_Selcan.service.ProductService;
import az.developia.ecommers_Selcan.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepo;
    
    private final UserRepository userRepo;
    
    private final UserService userService;

    public ProductServiceImpl(ProductRepository productRepo, UserRepository userRepo, UserService userService) {
        this.productRepo = productRepo;
        this.userRepo = userRepo;
        this.userService = userService;
    }
     

    private UserEntity requireUser(String username) {
        return userRepo.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + username));
    }

    private ProductEntity requireOwnedProduct(Long id, String adminUsername){
        ProductEntity p = productRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found: " + id));
        if (p.getUser() == null || !p.getUser().getUsername().equals(adminUsername)){
            throw new IllegalArgumentException("You are not the owner of this product");
        }
        return p;
    }

    @Override
    public ProductResponse add(ProductDTO dto ) {
    	String adminUsername = userService.username();
    	
        UserEntity admin = requireUser(adminUsername);
        ProductEntity saved = productRepo.save(EcommersMapper.toEntity(dto, admin));
        return EcommersMapper.toResponse(saved);
    }

    @Override
    public List<ProductResponse> findAll(String adminUsername) {
        UserEntity admin = requireUser(adminUsername);
        return productRepo.findByUser(admin)
                .stream().map(EcommersMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<ProductResponse> searchForAdmin(String name, String adminUsername) {
        UserEntity admin = requireUser(adminUsername);
        return productRepo.findByUser(admin).stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .map(EcommersMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<ProductResponse> searchForCustomer(String name) {
        return productRepo.findByNameContainingIgnoreCase(name).stream()
                .filter(p -> p.getQuantity() > 0)
                .map(EcommersMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public void delete(Long id, String adminUsername) {
        ProductEntity p = requireOwnedProduct(id, adminUsername);
        productRepo.delete(p);
    }

    @Override
    public ProductResponse update(Long id, ProductDTO dto, String adminUsername) {
        ProductEntity p = requireOwnedProduct(id, adminUsername);
        p.setName(dto.getName());
        p.setPrice(dto.getPrice());
        p.setQuantity(dto.getQuantity());
        return EcommersMapper.toResponse(productRepo.save(p));
    }
}
