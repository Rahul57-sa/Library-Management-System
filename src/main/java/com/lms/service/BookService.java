package com.lms.service;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.lms.dto.BookDto;
import com.lms.entity.Book;
import com.lms.entity.Library;
import com.lms.entity.User;
import com.lms.exception.AddressNotFoundException;
import com.lms.exception.BookNotFoundException;
import com.lms.repository.BookRepository;
import com.lms.repository.LibraryRepository;
import com.lms.repository.UserRepository;
import com.lms.util.LibraryMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookService implements IBookService {
	
	 private final BookRepository bookRepository;
	 private final LibraryRepository libraryRepository;
	 private final UserRepository userRepository;
	 private final LibraryMapper libraryMapper;

	@Override
	public ResponseEntity<Void> saveBook(BookDto bookDto , int userId , int libraryId) {
		Book book = libraryMapper.convertBookDtoToEntity(bookDto);
		HttpHeaders headers = new HttpHeaders();
		Optional<User> optionalUser = userRepository.findById(userId);
		Optional<Library> optionalLibrary = libraryRepository.findById(libraryId);
		if(optionalUser.isPresent() && optionalLibrary.isPresent()) {
			User user = optionalUser.get();
			Library library = optionalLibrary.get();

			List<Book> bookList = library.getBooks();
			if(bookList == null) bookList = new ArrayList<Book>();
			bookList.add(book);
			library.setBooks(bookList);
			
			if(user != null) {
			List<User> listUser = book.getUsers();
			
			if(listUser == null) {
				listUser = new ArrayList<User>();
			}
			listUser.add(user);
			
			book.setUsers(listUser);
			book.setBorrowTime(null);
			book.setReturnTime(null);
			bookRepository.save(book);
			headers.add("message", "book saved successfully");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
		
			
			}else {
			throw new BookNotFoundException("book not saved , user not found");
			}
		}else {
		throw new BookNotFoundException("book not saved");
		}
	}

	@Override
	public ResponseEntity<Void> updateBook(BookDto bootDto) {
		HttpHeaders headers = new HttpHeaders();
		Book book = libraryMapper.convertBookDtoToEntity(bootDto);
		Optional<Book> optional = bookRepository.findById(book.getBookId());
		if(optional.isPresent()) {
		List<User> userList = optional.get().getUsers();
		
		if(userList != null) {
			book.setBorrowTime(optional.get().getBorrowTime());
			book.setReturnTime(optional.get().getReturnTime());
			book.setUsers(userList);
			bookRepository.save(book);
			headers.add("message", "book updated successfully");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
		
		}else {
			throw new BookNotFoundException("book not updated , usser List is null");
	
		}
		}else {
		throw new BookNotFoundException("book not updated");
		}
	}

	@Override
	public ResponseEntity<Void> deleteBook(int bookId) {
		HttpHeaders headers = new HttpHeaders();
		bookRepository.deleteById(bookId);
		headers.add("message", "book deleted successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
	
	}

	@Override
	public ResponseEntity<Book> getBookById(int bookId) {
		HttpHeaders headers = new HttpHeaders();
		Optional<Book> optional = bookRepository.findById(bookId);
		if(optional.isPresent()) {
			Book book = optional.get();
			headers.add("message", "book found for this id");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(book);
		
		}else {
		throw new BookNotFoundException("book not found for this id");

		}
	}

	@Override
	public ResponseEntity<List<Book>> getAllBook() {
		HttpHeaders headers = new HttpHeaders();
		List<Book> bookList = bookRepository.findAll();
		headers.add("message", "all book found successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(bookList);
	
	}
	
	@Override
	public ResponseEntity<Optional<Book>> findByTitle(String title){
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", " book found based on title successfully");
		Optional<Book> bookByTitle = bookRepository.findByTitle(title);
		if(bookByTitle.isPresent()) {
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(bookByTitle);
		}else {
			throw new BookNotFoundException("book not found for this title");
		}
		
	}
	
	@Override
	public ResponseEntity<List<Book>> findByAuthor(String author){
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "all book found based on author successfully");
		List<Book> listBook =  bookRepository.findByAuthor(author);
		if(listBook != null) {
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(listBook);
		}else {
			throw new BookNotFoundException("books not found for this author");
		}
	}
	
	@Override
	public ResponseEntity<List<Book>> findByCategory(String category){
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "all book found for this category successfully");
		List<Book> listBook =  bookRepository.findByCategory(category);
		if(listBook != null) {
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(listBook);
		}else {
			throw new BookNotFoundException("books not found for this category");
		}
	}
	
	@Override
	public ResponseEntity<List<Book>> findByCopiesGreaterThan(int copies){
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "all book which is greather then copies found based on copies");
		List<Book> listBook =  bookRepository.findByCopiesGreaterThan(copies);
		if(listBook != null) {
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(listBook);
		}else {
			throw new BookNotFoundException("books not found for this copies");
		}
	}
	
	@Override
	public ResponseEntity<Book> borrowBook(int bookId , int userId){
			Optional<Book> optionalBook = bookRepository.findById(bookId);
			Optional<User> optionalUser = userRepository.findById(userId);
			
			if(optionalUser.isPresent() && optionalBook.isPresent() && optionalBook.get().getCopies() > 0) {
				Book book = optionalBook.get();
				User user = optionalUser.get();
				
				List<User> users = book.getUsers();
				if(users == null) users = new ArrayList<>();
				users.add(user);
				book.setBorrowTime(LocalDateTime.now());
				book.setCopies(book.getCopies()-1);
				book.setUsers(users);
				bookRepository.save(book);
				return ResponseEntity.status(HttpStatus.OK).body(book);
			}
			throw new BookNotFoundException("borrow time is not set");
	}
	
	@Override
	public ResponseEntity<Book> returnBook(int bookId , int libraryId){
		Optional<Book> optionalBook = bookRepository.findById(bookId);
		Optional<Library> optionalLibrary = libraryRepository.findById(libraryId);
		
		if(optionalBook.isPresent() && optionalLibrary.isPresent() && optionalBook.get().getBorrowTime() != null && optionalBook.get().getCopies() > 0) {
			Book book = optionalBook.get();
			Library library = optionalLibrary.get();
			
			List<Book> books = library.getBooks();
			if(books == null) books = new ArrayList<>();
			books.add(book);
			book.setReturnTime(LocalDateTime.now());
			book.setCopies(book.getCopies()+1);
			library.setBooks(books);
			bookRepository.save(book);
			return ResponseEntity.status(HttpStatus.OK).body(book);
		}
		throw new BookNotFoundException("return tiomee is not set");
	}
	
	
}
