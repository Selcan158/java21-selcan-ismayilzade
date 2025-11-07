package az.developia.ecommers_Selcan.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import az.developia.ecommers_Selcan.dto.ProductDTO;
import az.developia.ecommers_Selcan.response.ProductResponse;
import az.developia.ecommers_Selcan.service.ProductService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class ProductController {

	private final ProductService service;

	public ProductController(ProductService service) {
		this.service = service;
	}

	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@PostMapping
	public ProductResponse add(@Valid @RequestBody ProductDTO dto) {
		return service.add(dto);
	}

	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@GetMapping
	public List<ProductResponse> all() {
		return service.findAll();
	}

	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@GetMapping("/search")
	public List<ProductResponse> searchForAdmin(@RequestParam String name) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		return service.searchForAdmin(name, username);
	}

	@PreAuthorize("hasRole('ROLE_CUSTOMER')")
	@GetMapping("/search-for-customer")
	public List<ProductResponse> searchForCustomer(@RequestParam String name) {
		return service.searchForCustomer(name);
	}

	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		service.delete(id);
	}

	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@PutMapping("/{id}")
	public ProductResponse update(@PathVariable Long id, @Valid @RequestBody ProductDTO dto) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		return service.update(id, dto, username);
	}
}
