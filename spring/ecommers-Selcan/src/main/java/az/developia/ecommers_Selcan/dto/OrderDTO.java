package az.developia.ecommers_Selcan.dto;

import jakarta.validation.constraints.NotBlank;

public class OrderDTO {
    @NotBlank
    private String address;

    @NotBlank
    private String phone;

    public OrderDTO() {}

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
