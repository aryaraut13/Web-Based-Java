package example.spring.security.db.jwt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import example.spring.security.db.jwt.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer>{

}
