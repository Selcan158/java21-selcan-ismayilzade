package az.developia.ecommers_Selcan.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import az.developia.ecommers_Selcan.dto.OrderDTO;
import az.developia.ecommers_Selcan.entity.BasketEntity;
import az.developia.ecommers_Selcan.entity.OrderEntity;
import az.developia.ecommers_Selcan.entity.ProductEntity;
import az.developia.ecommers_Selcan.entity.UserEntity;
import az.developia.ecommers_Selcan.mapper.EcommersMapper;
import az.developia.ecommers_Selcan.repository.BasketRepository;
import az.developia.ecommers_Selcan.repository.OrderRepository;
import az.developia.ecommers_Selcan.repository.ProductRepository;
import az.developia.ecommers_Selcan.repository.UserRepository;
import az.developia.ecommers_Selcan.response.OrderResponse;
import az.developia.ecommers_Selcan.service.OrderService;
import jakarta.persistence.EntityNotFoundException;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

	private final OrderRepository orderRepo;
	private final BasketRepository basketRepo;
	private final UserRepository userRepo;
	private final ProductRepository productRepo;

	public OrderServiceImpl(OrderRepository orderRepo, BasketRepository basketRepo, UserRepository userRepo,
			ProductRepository productRepo) {
		this.orderRepo = orderRepo;
		this.basketRepo = basketRepo;
		this.userRepo = userRepo;
		this.productRepo = productRepo;
	}

	private UserEntity requireUser(String username) {
		return userRepo.findByUsername(username)
				.orElseThrow(() -> new EntityNotFoundException("User not found: " + username));
	}

	@Override
	public OrderResponse createOrderFromBasket(OrderDTO dto, String customerUsername) {
		UserEntity customer = requireUser(customerUsername);
		List<BasketEntity> items = basketRepo.findByUserAndOrderIsNull(customer);

		if (items.isEmpty()) {
			throw new IllegalArgumentException("Basket is empty");
		}

		for (BasketEntity b : items) {
			ProductEntity p = b.getProduct();
			if (p.getQuantity() < b.getQuantity()) {
				throw new IllegalArgumentException("Not enough stock for product: " + p.getName());
			}
			p.setQuantity(p.getQuantity() - b.getQuantity());
			productRepo.save(p);
		}

		OrderEntity order = new OrderEntity();
		order.setRegisterDate(LocalDateTime.now());
		order.setAddress(dto.getAddress());
		order.setPhone(dto.getPhone());
		order.setUser(customer);

		for (BasketEntity b : items) {
			b.setOrder(order);
		}

		order.setItems(items);

		OrderEntity saved = orderRepo.save(order);
		return EcommersMapper.toResponse(saved);
	}

	@Override
	public List<OrderResponse> filterByDateForAdmin(LocalDate begin, LocalDate end, String adminUsername) {
		LocalDateTime b = begin.atStartOfDay();
		LocalDateTime e = end.plusDays(1).atStartOfDay().minusNanos(1);
		return orderRepo.findByRegisterDateBetween(b, e).stream().map(EcommersMapper::toResponse)
				.collect(Collectors.toList());
	}

	@Override
	public List<OrderResponse> filterByDateForCustomer(LocalDate begin, LocalDate end, String customerUsername) {
		UserEntity customer = requireUser(customerUsername);
		LocalDateTime b = begin.atStartOfDay();
		LocalDateTime e = end.plusDays(1).atStartOfDay().minusNanos(1);
		return orderRepo.findByUserAndRegisterDateBetween(customer, b, e).stream().map(EcommersMapper::toResponse)
				.collect(Collectors.toList());
	}

	public List<OrderResponse> getOrdersForCustomer(String username) {
		UserEntity customer = requireUser(username);
		return orderRepo.findByUser(customer).stream().map(EcommersMapper::toResponse).collect(Collectors.toList());
	}

	public List<OrderResponse> getOrdersForAdmin(String adminUsername) {
		UserEntity admin = requireUser(adminUsername);
		List<OrderEntity> allOrders = orderRepo.findAll();

		return allOrders.stream().filter(
				o -> o.getItems().stream().anyMatch(b -> b.getProduct().getUser().getId().equals(admin.getId())))
				.map(EcommersMapper::toResponse).collect(Collectors.toList());
	}
}
