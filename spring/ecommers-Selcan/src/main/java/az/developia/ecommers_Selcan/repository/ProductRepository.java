package az.developia.ecommers_Selcan.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import az.developia.ecommers_Selcan.entity.*;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    List<ProductEntity> findByUser(UserEntity owner);
    List<ProductEntity> findByNameContainingIgnoreCase(String name);
}
