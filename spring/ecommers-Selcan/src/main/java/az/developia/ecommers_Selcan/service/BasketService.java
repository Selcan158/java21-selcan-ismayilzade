package az.developia.ecommers_Selcan.service;

import az.developia.ecommers_Selcan.dto.BasketDTO;
import az.developia.ecommers_Selcan.response.BasketResponse;

public interface BasketService {
    BasketResponse addToBasket(BasketDTO dto, String customerUsername);
    void deleteFromBasket(Long basketItemId, String customerUsername);
}
