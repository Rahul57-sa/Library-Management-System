package com.lms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.lms.dto.BookDto;
import com.lms.entity.Book;

public interface IBookService {

	public ResponseEntity<Void> saveBook(BookDto bookDto  , int userId , int libraryId);
	public ResponseEntity<Void> updateBook(BookDto bootDto);
	public ResponseEntity<Void> deleteBook(int bookId);
	public ResponseEntity<Book> getBookById(int bookId);
	public ResponseEntity<List<Book>> getAllBook();
	public ResponseEntity<Book> borrowBook(int bookId , int userId);
	public ResponseEntity<Book> returnBook(int bookId , int libraryId);
	
	public ResponseEntity<Optional<Book>> findByTitle(String title);
	public ResponseEntity<List<Book>> findByAuthor(String author);
	public ResponseEntity<List<Book>> findByCategory(String category);
	public ResponseEntity<List<Book>> findByCopiesGreaterThan(int copies);

}
