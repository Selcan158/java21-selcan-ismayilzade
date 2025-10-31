package az.developia.ecommers_Selcan.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import az.developia.ecommers_Selcan.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    boolean existsByUsername(String username);
    Optional<UserEntity> findByUsername(String username);
}
