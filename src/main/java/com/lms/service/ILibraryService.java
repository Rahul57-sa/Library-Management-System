package com.lms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.lms.dto.LibraryDto;
import com.lms.entity.Library;

public interface ILibraryService {
	public ResponseEntity<Void> saveLibrary(LibraryDto libraryDto ,  int addressId);
	public ResponseEntity<Void> updateLibrary(LibraryDto libraryDto);
	public ResponseEntity<Void> deleteLibrary(int libraryId);
	public ResponseEntity<Library> findLibraryById( int libraryId);
	public ResponseEntity<List<Library>> findAllLibrary();
	
	public ResponseEntity<Optional<Library>> findByLibraryName(String libraryName);
	public ResponseEntity<Optional<Library>> findByPhoneNumber(long phoneNumber);
	
}
