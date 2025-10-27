package az.developia.ecommers_Selcan.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AddProductRequest {
    @NotBlank @Size(min=1, max=40)
    private String name;

    @Min(0)
    private Double price;

    @Min(0)
    private Integer quantity;

    private Long adminUserId;

    public AddProductRequest(){}

    public String getName(){ return name; }
    public void setName(String name){ this.name=name; }
    public Double getPrice(){ return price; }
    public void setPrice(Double price){ this.price=price; }
    public Integer getQuantity(){ return quantity; }
    public void setQuantity(Integer quantity){ this.quantity=quantity; }
    public Long getAdminUserId(){ return adminUserId; }
    public void setAdminUserId(Long adminUserId){ this.adminUserId=adminUserId; }
}
