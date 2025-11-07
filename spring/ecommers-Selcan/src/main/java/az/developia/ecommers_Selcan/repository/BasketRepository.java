package az.developia.ecommers_Selcan.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import az.developia.ecommers_Selcan.entity.BasketEntity;
import az.developia.ecommers_Selcan.entity.UserEntity;

public interface BasketRepository extends JpaRepository<BasketEntity, Long> {

	List<BasketEntity> findByUserAndOrderIsNull(UserEntity user);

	boolean existsByIdAndUser(Long id, UserEntity user);

	@Override
	void deleteById(Long id);
}
