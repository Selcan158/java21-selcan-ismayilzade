package az.developia.java21SelcanLibrarian.controller;

import az.developia.java21SelcanLibrarian.model.Book;
import az.developia.java21SelcanLibrarian.exception.MyException;
import az.developia.java21SelcanLibrarian.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<?> addBook(@RequestBody Book book) {
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            throw new MyException("Kitabın adı boş ola bilməz", 400, "bad request", "dev", null);
        }
        if (book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
            throw new MyException("Müəllif adı boş ola bilməz", 400, "bad request", "dev", null);
        }
        if (book.getPrice() <= 0) {
            throw new MyException("Qiymət sıfırdan böyük olmalıdır", 400, "bad request", "dev", null);
        }

        bookService.addBook(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }

    @GetMapping
    public ResponseEntity<?> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }
}
