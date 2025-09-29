package az.developia.SelcanCarProject.response;

import java.time.LocalDate;

public class ContractResponse {

    private Long id;
    private LocalDate contractDate;
    private Integer length;

    public ContractResponse() {}
    public ContractResponse(Long id, LocalDate contractDate, Integer length) {
        this.id = id;
        this.contractDate = contractDate;
        this.length = length;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getContractDate() { return contractDate; }
    public void setContractDate(LocalDate contractDate) { this.contractDate = contractDate; }

    public Integer getLength() { return length; }
    public void setLength(Integer length) { this.length = length; }
}
