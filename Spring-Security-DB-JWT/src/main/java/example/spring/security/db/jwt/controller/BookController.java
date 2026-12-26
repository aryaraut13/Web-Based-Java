package example.spring.security.db.jwt.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import example.spring.security.db.jwt.entity.Book;
import example.spring.security.db.jwt.service.BookService;

@RestController
@RequestMapping("/books")
public class BookController {
	@Autowired
	private BookService service;
	
	@GetMapping
	public Collection<Book> retrieveAll(){
		return service.retrieveAll();
	}
	
	@PostMapping
	public void create(@RequestBody Book book) {
		service.create(book);
	}
}
