package az.developia.ecommers_Selcan.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class BasketDTO {
    @NotNull
    private Long productId;

    @Min(1)
    private int quantity;

    public BasketDTO() {}

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
