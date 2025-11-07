package az.developia.ecommers_Selcan.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import az.developia.ecommers_Selcan.dto.BasketDTO;
import az.developia.ecommers_Selcan.entity.BasketEntity;
import az.developia.ecommers_Selcan.entity.ProductEntity;
import az.developia.ecommers_Selcan.entity.UserEntity;
import az.developia.ecommers_Selcan.mapper.EcommersMapper;
import az.developia.ecommers_Selcan.repository.BasketRepository;
import az.developia.ecommers_Selcan.repository.ProductRepository;
import az.developia.ecommers_Selcan.repository.UserRepository;
import az.developia.ecommers_Selcan.response.BasketResponse;
import az.developia.ecommers_Selcan.service.BasketService;
import jakarta.persistence.EntityNotFoundException;

@Service
@Transactional
public class BasketServiceImpl implements BasketService {

	private final BasketRepository basketRepo;
	private final ProductRepository productRepo;
	private final UserRepository userRepo;

	public BasketServiceImpl(BasketRepository basketRepo, ProductRepository productRepo, UserRepository userRepo) {
		this.basketRepo = basketRepo;
		this.productRepo = productRepo;
		this.userRepo = userRepo;
	}

	private UserEntity requireUser(String username) {
		return userRepo.findByUsername(username)
				.orElseThrow(() -> new EntityNotFoundException("User not found: " + username));
	}

	private ProductEntity requireProduct(Long id) {
		return productRepo.findById(id).orElseThrow(() -> new EntityNotFoundException("Product not found: " + id));
	}

	@Override
	public BasketResponse addToBasket(BasketDTO dto, String customerUsername) {
		UserEntity customer = requireUser(customerUsername);
		ProductEntity product = requireProduct(dto.getProductId());

		if (product.getQuantity() < dto.getQuantity()) {
			throw new IllegalArgumentException("Not enough product quantity in stock.");
		}

		BasketEntity existing = basketRepo.findByUserAndOrderIsNull(customer).stream()
				.filter(b -> b.getProduct().getId().equals(product.getId())).findFirst().orElse(null);

		if (existing != null) {
			existing.setQuantity(existing.getQuantity() + dto.getQuantity());
			BasketEntity updated = basketRepo.save(existing);
			return EcommersMapper.toResponse(updated);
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
		BasketEntity basketItem = basketRepo.findById(basketItemId)
				.orElseThrow(() -> new EntityNotFoundException("Basket item not found: " + basketItemId));

		if (!basketItem.getUser().getId().equals(customer.getId())) {
			throw new IllegalArgumentException("You can only delete your own basket items.");
		}

		basketRepo.delete(basketItem);
	}

	public List<BasketResponse> viewBasket(String username) {
		UserEntity user = requireUser(username);
		return basketRepo.findByUserAndOrderIsNull(user).stream().map(EcommersMapper::toResponse)
				.collect(Collectors.toList());
	}
}
