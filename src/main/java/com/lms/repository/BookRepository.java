package com.lms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lms.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {
	public Optional<Book> findByTitle(String title);
	public List<Book> findByAuthor(String author);
	public List<Book> findByCategory(String category);
	public List<Book> findByCopiesGreaterThan(int copies);

}
