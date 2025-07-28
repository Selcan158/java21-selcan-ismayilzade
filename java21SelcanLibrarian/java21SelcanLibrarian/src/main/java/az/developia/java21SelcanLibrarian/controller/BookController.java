package az.developia.java21SelcanLibrarian.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import az.developia.java21SelcanLibrarian.dto.BookDTO;
import az.developia.java21SelcanLibrarian.request.BookUpdateDTO;
import az.developia.java21SelcanLibrarian.service.BookService;
import az.developia.java21SelcanLibrarian.exception.MyException;

@RestController
@RequestMapping("/books")
public class BookController {

	@Autowired
	private BookService service;

	@GetMapping
	public List<BookDTO> findAll(@RequestParam(name = "search", required = false, defaultValue = "") String search) {
		return service.findAll(search);
	}

	@PostMapping
	public void addBook(@RequestBody BookDTO book) {
		if (book.getName() == null || book.getName().trim().isEmpty()) {
			throw new MyException("Kitab adı mütləqdir", 400, "bad request", "Book name is null or empty", null);
		}
		service.addBook(book);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
		if (service.deleteBook(id)) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}

	@PutMapping
	public ResponseEntity<BookUpdateDTO> updateBook(@RequestBody BookUpdateDTO req) {
		if (service.updateBook(req)) {
			return ResponseEntity.ok(req);
		}
		return ResponseEntity.notFound().build();
	}
}
