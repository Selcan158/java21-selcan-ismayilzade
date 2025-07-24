package az.developia.java21SelcanLibrarian.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import az.developia.java21SelcanLibrarian.dto.BookDTO;
import az.developia.java21SelcanLibrarian.repository.BookRepository;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookRepository repository;

    @PostMapping
    public void saveBook(@RequestBody BookDTO book) {
        repository.save(book);
    }

    @GetMapping
    public List<BookDTO> findBooks(@RequestParam String name) {
        return repository.findBooksByName(name);
    }
}
