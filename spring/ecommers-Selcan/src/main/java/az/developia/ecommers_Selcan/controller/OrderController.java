package az.developia.ecommers_Selcan.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import az.developia.ecommers_Selcan.dto.OrderDTO;
import az.developia.ecommers_Selcan.response.OrderResponse;
import az.developia.ecommers_Selcan.service.OrderService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/orders")
public class OrderController {

	private final OrderService service;

	public OrderController(OrderService service) {
		this.service = service;
	}

	@PreAuthorize("hasRole('ROLE_CUSTOMER')")
	@PostMapping
	public OrderResponse create(@Valid @RequestBody OrderDTO dto) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		return service.createOrderFromBasket(dto, username);
	}

	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@PostMapping("/filter-date")
	public List<OrderResponse> filterForAdmin(@RequestParam LocalDate beginDate, @RequestParam LocalDate endDate) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		return service.filterByDateForAdmin(beginDate, endDate, username);
	}

	@PreAuthorize("hasRole('ROLE_CUSTOMER')")
	@PostMapping("/filter-date/for-customer")
	public List<OrderResponse> filterForCustomer(@RequestParam LocalDate beginDate, @RequestParam LocalDate endDate) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		return service.filterByDateForCustomer(beginDate, endDate, username);
	}
}
