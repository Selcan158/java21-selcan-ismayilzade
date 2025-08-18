package az.developia.java21SelcanLibrarian.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import az.developia.java21SelcanLibrarian.entity.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
    Optional<StudentEntity> findByEmail(String email);
}
