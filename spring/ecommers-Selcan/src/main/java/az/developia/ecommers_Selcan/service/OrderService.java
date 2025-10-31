package az.developia.ecommers_Selcan.service;

import java.time.LocalDate;
import java.util.List;

import az.developia.ecommers_Selcan.dto.OrderDTO;
import az.developia.ecommers_Selcan.response.OrderResponse;

public interface OrderService {
    OrderResponse createOrderFromBasket(OrderDTO dto, String customerUsername);
    List<OrderResponse> filterByDateForAdmin(LocalDate begin, LocalDate end, String adminUsername);
    List<OrderResponse> filterByDateForCustomer(LocalDate begin, LocalDate end, String customerUsername);
}
