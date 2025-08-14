package az.developia.java21SelcanLibrarian.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import az.developia.java21SelcanLibrarian.dto.BookDTO;
import az.developia.java21SelcanLibrarian.entity.BookEntity;
import az.developia.java21SelcanLibrarian.service.BookService;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService service;

    @GetMapping
    public List<BookEntity> getAllBooks() {
        return service.findAll();
    }

    @PostMapping
    public void addBook(@RequestBody BookDTO book) {
        service.addBook(book);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookEntity> getBookById(@PathVariable Integer id) {
        Optional<BookEntity> book = service.getBookById(id);
        return book.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Integer id) {
        if (service.deleteBook(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
