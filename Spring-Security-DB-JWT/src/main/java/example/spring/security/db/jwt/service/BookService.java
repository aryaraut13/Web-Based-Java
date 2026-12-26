package example.spring.security.db.jwt.service;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import example.spring.security.db.jwt.entity.Book;
import example.spring.security.db.jwt.repo.BookRepository;
@Service
public class BookService {
	@Autowired
	private BookRepository repository;
	
	public Collection<Book> retrieveAll(){
		return repository.findAll();
	}
	
	public void create(Book book) {
		repository.save(book);
	}
}
