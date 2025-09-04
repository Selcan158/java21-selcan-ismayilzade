package az.developia.SelcanCarProject.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CarUpdateRequest {

    @NotNull
    private Long id;

    @NotBlank
    @Size(min = 2, max = 80)
    private String brand;

    @NotBlank
    @Size(min = 1, max = 120)
    private String model;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true, message = "price minimum 0 olmalıdır")
    private Double price;

    public CarUpdateRequest() { }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
