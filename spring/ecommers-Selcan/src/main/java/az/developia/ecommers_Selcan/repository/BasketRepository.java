package az.developia.ecommers_Selcan.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import az.developia.ecommers_Selcan.entity.*;

public interface BasketRepository extends JpaRepository<BasketEntity, Long> {
    List<BasketEntity> findByUserAndOrderIsNull(UserEntity user);
    
    void deleteByIdAndUserId(Long id, Long userId);
}
