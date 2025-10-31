package az.developia.ecommers_Selcan.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import az.developia.ecommers_Selcan.dto.OrderDTO;
import az.developia.ecommers_Selcan.response.OrderResponse;
import az.developia.ecommers_Selcan.service.OrderService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;
    public OrderController(OrderService service){ this.service = service; }

    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping
    public OrderResponse create(@Valid @RequestBody OrderDTO dto,
                                @RequestParam String username){
        return service.createOrderFromBasket(dto, username);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/filter-date")
    public List<OrderResponse> filterForAdmin(@RequestParam LocalDate beginDate,
                                              @RequestParam LocalDate endDate,
                                              @RequestParam String username){
        return service.filterByDateForAdmin(beginDate, endDate, username);
    }

    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping("/filter-date/for-customer")
    public List<OrderResponse> filterForCustomer(@RequestParam LocalDate beginDate,
                                                 @RequestParam LocalDate endDate,
                                                 @RequestParam String username){
        return service.filterByDateForCustomer(beginDate, endDate, username);
    }
}
