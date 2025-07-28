package az.developia.java21SelcanLibrarian.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import az.developia.java21SelcanLibrarian.dto.BookDTO;
import az.developia.java21SelcanLibrarian.repository.BookRepository;
import az.developia.java21SelcanLibrarian.request.BookUpdateDTO;

@Service
public class BookService {

	@Autowired
	private BookRepository repository;

	public void addBook(BookDTO book) {
		repository.save(book);
	}

	public List<BookDTO> findAll(String s) {
		return repository.findAll(s);
	}

	public boolean deleteBook(Long id) {
		return repository.deleteById(id);
	}

	public boolean updateBook(BookUpdateDTO req) {
		return repository.updateBook(req);
	}
}
