package az.developia.java21SelcanLibrarian.service;

import az.developia.java21SelcanLibrarian.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Kitab əlavə olundu: " + book.getTitle());
    }

    public List<Book> getAllBooks() {
        return books;
    }
}
