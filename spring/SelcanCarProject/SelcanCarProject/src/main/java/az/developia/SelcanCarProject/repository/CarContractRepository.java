package az.developia.SelcanCarProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import az.developia.SelcanCarProject.entity.ContractEntity;

public interface CarContractRepository extends JpaRepository<ContractEntity, Long> {
}
