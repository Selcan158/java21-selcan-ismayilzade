package az.developia.java21SelcanLibrarian.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import az.developia.java21SelcanLibrarian.dto.BookDTO;
import az.developia.java21SelcanLibrarian.entity.BookEntity;
import az.developia.java21SelcanLibrarian.repository.BookRepository;

@Service
public class BookService {

    @Autowired
    private BookRepository repository;

    public void addBook(BookDTO book) {
        List<BookEntity> kitablar = new ArrayList<>();
        for (int i = 1; i <= 10; i++) { // İstəyirsən sayını dəyişə bilərsən
            BookEntity en = new BookEntity();
            en.setAuthor("Qaraqan");
            en.setColor("ağ");
            en.setName("Evakuasiya");
            en.setPageCount(300 + i);
            en.setPrice(50.0 + i);
            kitablar.add(en);
        }
        repository.saveAll(kitablar);
    }

    public List<BookEntity> findAll() {
        return repository.findAll();
    }

    public Optional<BookEntity> getBookById(Integer id) {
        return repository.findById(id);
    }

    public boolean deleteBook(Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
