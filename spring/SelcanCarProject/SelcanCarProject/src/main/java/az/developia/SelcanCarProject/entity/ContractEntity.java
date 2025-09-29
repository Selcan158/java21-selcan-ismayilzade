package az.developia.SelcanCarProject.entity;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
@Table(name = "contracts")
public class ContractEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate contractDate;

    private Integer length;

    @ManyToOne
    @JoinColumn(name = "car_id")
    private CarEntity car;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getContractDate() { return contractDate; }
    public void setContractDate(LocalDate contractDate) { this.contractDate = contractDate; }

    public Integer getLength() { return length; }
    public void setLength(Integer length) { this.length = length; }

    public CarEntity getCar() { return car; }
    public void setCar(CarEntity car) { this.car = car; }
}
