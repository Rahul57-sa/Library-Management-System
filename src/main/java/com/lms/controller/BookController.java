package com.lms.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lms.dto.BookDto;
import com.lms.entity.Book;
import com.lms.service.IBookService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/book")
public class BookController {
	
	private final IBookService bookService;

	@Operation(operationId = "CreateBook" , summary = "adding new book",description = "This REST end point is to create new book")
	@ApiResponses(value = {@ApiResponse(responseCode = "201" , description = "creates book"),
						   @ApiResponse(responseCode = "400" , description = "book not created , invalid data")
	})
	@PostMapping("/savebook/userId/{userId}/libraryId/{libraryId}")
	public ResponseEntity<Void> saveBook(@Valid @RequestBody BookDto bookDto ,@Valid @PathVariable("userId") int userId ,@Valid @PathVariable("libraryId") int libraryId) {
		return bookService.saveBook(bookDto , userId , libraryId);
	}
	
	@Operation(operationId = "UpdateBook" , summary = "updateing existing book",description = "This REST end point is to update existing book")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "update book"),
			   @ApiResponse(responseCode = "400" , description = "book not updated , invalid data")
	})
	@PutMapping("/updateBook")
	public ResponseEntity<Void> updateBook(@Valid @RequestBody BookDto bootDto) {
		return bookService.updateBook(bootDto);
	}
	
	@Operation(operationId = "DeleteBook" , summary = "deleteing existing book",description = "This REST end point is to delete existing book based on book id")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "delete book"),
			   @ApiResponse(responseCode = "404" , description = "book not deleted , book not founded ")
	})
	@DeleteMapping("/deleteBook/bookId/{bookId}")
	public ResponseEntity<Void> deleteBook(@Valid @PathVariable("bookId") int bookId) {
		return bookService.deleteBook(bookId);
	}
	
	@Operation(operationId = "FetchBook" , summary = "fetch one book" , description = "This REST end point is used to fetch one book based on book id")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200" , description = "Fetching book using book id and return book entity"),
			@ApiResponse(responseCode = "404" , description = "book not found for this id")
			
	})
	@GetMapping("/getBook/bookId/{bookId}")
	public ResponseEntity<Book> getBookById(@Valid @PathVariable("bookId") int bookId) {
		return bookService.getBookById(bookId);
	}
	
	@Operation(operationId = "FetchAllBooks" , summary = "fetch all books" , description = "This REST end point is used to fetch all books")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200" , description = "Fetching all books and return book entities"),
			@ApiResponse(responseCode = "404" , description = "books not found")
			
	})
	@GetMapping("/getAllBook")
	public ResponseEntity<List<Book>> getAllBook(){
		return bookService.getAllBook();
	}
	
	@Operation(operationId = "FetchBook" , summary = "Fetch existing book",description = "This REST end point is fetch existing book based on book title")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "Fetching book using book title and return book entity"),
			   @ApiResponse(responseCode = "404" , description = "book not found for this book title")
	})
	@GetMapping("/getByTitle/bookTitle/{bookTitle}")
	public ResponseEntity<Optional<Book>> findByTitle(@Valid @PathVariable("bookTitle") String title){
		return bookService.findByTitle(title);
	}
	
	@Operation(operationId = "FetchBooks" , summary = "Fetch all existing Books",description = "This REST end point is fetch all existing books based on book author")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "Fetching all books using  book author and return book entities"),
			   @ApiResponse(responseCode = "404" , description = "books not found for this book author")
	})
	@GetMapping("/getByAuthor/bookAuthor/{bookAuthor}")
	public ResponseEntity<List<Book>> findByAuthor(@Valid @PathVariable("bookAuthor") String author){
		return bookService.findByAuthor(author);
	}
	
	@Operation(operationId = "FetchBooks" , summary = "Fetch all existing Books",description = "This REST end point is fetch all existing books based on book category")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "Fetching all books using  book category and return book entities"),
			   @ApiResponse(responseCode = "404" , description = "books not found for this book category")
	})
	@GetMapping("/getByCategory/bookCategory/{bookCategory}")
	public ResponseEntity<List<Book>> findByCategory(@Valid @PathVariable("bookCategory") String category){
		return bookService.findByCategory(category);
	}
	
	@Operation(operationId = "FetchBooks" , summary = "Fetch all existing Books",description = "This REST end point is fetch all existing books based on book copies which is grether then given copies")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "Fetching all books using  book copies which is grether then given copies and return book entities"),
			   @ApiResponse(responseCode = "404" , description = "books not found for this book copies")
	})
	@GetMapping("/getByCopiesGreterThan/bookCopies/{bookCopies}")
	public ResponseEntity<List<Book>> findByCopiesGreaterThan(@Valid @PathVariable("bookCopies") int copies){
		return bookService.findByCopiesGreaterThan(copies);
	}
	
	@Operation(operationId = "UpdateBookBorrowTime" , summary = "updateing book borrow time",description = "This REST end point is to update book borrow time based on book id and user id")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "update book borrow time based on book id and user id"),
			   @ApiResponse(responseCode = "400" , description = "book borrow time not updated , invalid data")
	})
	@PutMapping("/borrowBook/bookId/{bookId}/userId/{userId}")
	public ResponseEntity<Book> borrowBook(@Valid @PathVariable("bookId") int bookId ,@Valid @PathVariable("userId")  int userId){
		return bookService.borrowBook(bookId, userId);
	}
	
	@Operation(operationId = "UpdateBookReturnTime" , summary = "updateing book return time",description = "This REST end point is to update book return time based on book id and library id")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "update book return time based on book id and library id"),
			   @ApiResponse(responseCode = "400" , description = "book return time not updated , invalid data")
	})
	@PutMapping("/returnBook/bookId/{bookId}/libraryId/{libraryId}")
	public ResponseEntity<Book> returnBook(@Valid @PathVariable("bookId") int bookId ,@Valid @PathVariable("libraryId")  int libraryId){
		return bookService.returnBook(bookId, libraryId);
	}
}
