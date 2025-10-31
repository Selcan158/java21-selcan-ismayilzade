package az.developia.ecommers_Selcan.repository;

import az.developia.ecommers_Selcan.entity.AuthorityEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AuthorityRepository extends JpaRepository<AuthorityEntity, Long> {
    List<AuthorityEntity> findByUsername(String username);
}
