package az.developia.ecommers_Selcan.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import az.developia.ecommers_Selcan.dto.BasketDTO;
import az.developia.ecommers_Selcan.response.BasketResponse;
import az.developia.ecommers_Selcan.service.BasketService;
import az.developia.ecommers_Selcan.service.impl.BasketServiceImpl;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/basket")
public class BasketController {

	private final BasketService service;

	public BasketController(BasketService service) {
		this.service = service;
	}

	@PreAuthorize("hasRole('ROLE_CUSTOMER')")
	@PostMapping
	public BasketResponse add(@Valid @RequestBody BasketDTO dto) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		return service.addToBasket(dto, username);
	}

	@PreAuthorize("hasRole('ROLE_CUSTOMER')")
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		service.deleteFromBasket(id, username);
	}

	@PreAuthorize("hasRole('ROLE_CUSTOMER')")
	@GetMapping
	public List<BasketResponse> viewMyBasket() {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		return ((BasketServiceImpl) service).viewBasket(username);
	}
}
