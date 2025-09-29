package az.developia.SelcanCarProject.response;

import java.util.List;

public class CarResponse {

    private Long id;
    private String brand;
    private String model;
    private Double price;
    private List<ContractResponse> contracts;

    public CarResponse() {}

    public CarResponse(Long id, String brand, String model, Double price, List<ContractResponse> contracts) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.contracts = contracts;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public List<ContractResponse> getContracts() { return contracts; }
    public void setContracts(List<ContractResponse> contracts) { this.contracts = contracts; }
}
