package com.lms.exception;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.lms.util.ApiError;

@ControllerAdvice
public class LibraryManagementExceptionHandler {

	@ExceptionHandler(AddressNotFoundException.class)
	public ResponseEntity<Object> handleAddressNotFoundException(AddressNotFoundException exception){
		ApiError error = new ApiError();
		error.setStatus(HttpStatus.NOT_FOUND);
		error.setMessage(exception.getMessage());
		error.setTimestamp(LocalDateTime.now());
		
		List<String> details = new ArrayList<>();
		details.add("address not found");
		error.setDetails(details);
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}
	
	@ExceptionHandler(BookNotFoundException.class)
	public ResponseEntity<Object> handleBookNotFoundException(BookNotFoundException exception){
		ApiError error = new ApiError();
		error.setStatus(HttpStatus.NOT_FOUND);
		error.setMessage(exception.getMessage());
		error.setTimestamp(LocalDateTime.now());
		
		List<String> details = new ArrayList<>();
		details.add("book not found");
		error.setDetails(details);
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);

	}

	@ExceptionHandler(LibraryNotFoundException.class)
	public ResponseEntity<Object> handleLibraryNotFoundException(LibraryNotFoundException exception){
		ApiError error = new ApiError();
		error.setStatus(HttpStatus.NOT_FOUND);
		error.setMessage(exception.getMessage());
		error.setTimestamp(LocalDateTime.now());
		
		List<String> details = new ArrayList<>();
		details.add("library not found");
		error.setDetails(details);
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);

	}

	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<Object> handleUserNotFoundException(UserNotFoundException exception){
		ApiError error = new ApiError();
		error.setStatus(HttpStatus.NOT_FOUND);
		error.setMessage(exception.getMessage());
		error.setTimestamp(LocalDateTime.now());
		
		List<String> details = new ArrayList<>();
		details.add("user not found");
		error.setDetails(details);
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);

	}

}
