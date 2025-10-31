package az.developia.ecommers_Selcan.dto;

import jakarta.validation.constraints.*;

public class ProductDTO {
    @NotBlank @Size(min = 1, max = 40)
    private String name;

    @Min(0)
    private double price;

    @Min(0)
    private int quantity;

    public ProductDTO() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
