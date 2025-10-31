package az.developia.ecommers_Selcan.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import az.developia.ecommers_Selcan.dto.BasketDTO;
import az.developia.ecommers_Selcan.response.BasketResponse;
import az.developia.ecommers_Selcan.entity.*;
import az.developia.ecommers_Selcan.mapper.EcommersMapper;
import az.developia.ecommers_Selcan.repository.*;
import az.developia.ecommers_Selcan.service.BasketService;
import jakarta.persistence.EntityNotFoundException;

@Service
@Transactional
public class BasketServiceImpl implements BasketService {

    private final BasketRepository basketRepo;
    private final ProductRepository productRepo;
    private final UserRepository userRepo;

    public BasketServiceImpl(BasketRepository basketRepo,
                             ProductRepository productRepo,
                             UserRepository userRepo) {
        this.basketRepo = basketRepo;
        this.productRepo = productRepo;
        this.userRepo = userRepo;
    }

    private UserEntity requireUser(String username) {
        return userRepo.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + username));
    }

    private ProductEntity requireProduct(Long id){
        return productRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found: " + id));
    }

    @Override
    public BasketResponse addToBasket(BasketDTO dto, String customerUsername) {
        UserEntity customer = requireUser(customerUsername);
        ProductEntity product = requireProduct(dto.getProductId());

        if (product.getQuantity() < dto.getQuantity()){
            throw new IllegalArgumentException("Not enough product quantity");
        }

        BasketEntity b = new BasketEntity();
        b.setProduct(product);
        b.setQuantity(dto.getQuantity());
        b.setUser(customer);
        b.setOrder(null);

        BasketEntity saved = basketRepo.save(b);
        return EcommersMapper.toResponse(saved);
    }

    @Override
    public void deleteFromBasket(Long basketItemId, String customerUsername) {
        UserEntity customer = requireUser(customerUsername);
        basketRepo.deleteByIdAndUserId(basketItemId, customer.getId());
    }
}
