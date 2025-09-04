package az.developia.SelcanCarProject.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import az.developia.SelcanCarProject.entity.CarEntity;

public interface CarRepository extends JpaRepository<CarEntity, Long> {
    Page<CarEntity> findByBrandContainingIgnoreCaseAndModelContainingIgnoreCase(
            String brand, String model, Pageable pageable);
}
