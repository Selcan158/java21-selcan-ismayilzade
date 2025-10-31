package az.developia.ecommers_Selcan.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import az.developia.ecommers_Selcan.entity.*;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
    List<OrderEntity> findByUser(UserEntity user);
    List<OrderEntity> findByRegisterDateBetween(LocalDateTime begin, LocalDateTime end);
    List<OrderEntity> findByUserAndRegisterDateBetween(UserEntity user, LocalDateTime begin, LocalDateTime end);
}
