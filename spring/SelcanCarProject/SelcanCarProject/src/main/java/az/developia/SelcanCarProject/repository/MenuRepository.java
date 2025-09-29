package az.developia.SelcanCarProject.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import az.developia.SelcanCarProject.entity.MenuEntity;

public interface MenuRepository extends JpaRepository<MenuEntity, Long> {
    List<MenuEntity> findAllByLanguage(String language);
}
