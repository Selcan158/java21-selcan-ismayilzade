package az.developia.java21SelcanLibrarian.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import az.developia.java21SelcanLibrarian.entity.BookEntity;

public interface BookRepository extends JpaRepository<BookEntity, Integer> {

}
