package az.developia.java21SelcanLibrarian.controller;

import az.developia.java21SelcanLibrarian.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private List<Book> books = new ArrayList<>();

    // 1. Kitab siyahısını qaytarır
    @GetMapping
    public List<Book> getAllBooks() {
        return books;
    }

    // 2. Yeni kitab əlavə edir
    @PostMapping
    public void addBook(@RequestBody Book book) {
        books.add(book);
    }
}
