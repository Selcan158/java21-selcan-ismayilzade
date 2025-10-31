package az.developia.ecommers_Selcan.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import az.developia.ecommers_Selcan.dto.BasketDTO;
import az.developia.ecommers_Selcan.response.BasketResponse;
import az.developia.ecommers_Selcan.service.BasketService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/basket")
public class BasketController {

    private final BasketService service;
    
    public BasketController(BasketService service){
    	this.service = service; }

    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    @PostMapping
    public BasketResponse add(@Valid @RequestBody BasketDTO dto ){
    	String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return service.addToBasket(dto, username);
    }

    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, @RequestParam String username){
        service.deleteFromBasket(id, username);
    }
}
