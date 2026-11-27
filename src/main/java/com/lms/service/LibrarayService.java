package com.lms.service;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.lms.dto.LibraryDto;
import com.lms.entity.Address;
import com.lms.entity.Library;
import com.lms.exception.AddressNotFoundException;
import com.lms.exception.LibraryNotFoundException;
import com.lms.repository.AddressRepository;
import com.lms.repository.LibraryRepository;
import com.lms.util.LibraryMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LibrarayService implements ILibraryService {
	
	private final LibraryRepository libraryRepository;
	private final AddressRepository addressRepository;

	private final LibraryMapper libraryMapper;
	
	
	@Override
	public ResponseEntity<Void> saveLibrary(LibraryDto libraryDto , int addressId) {
		int address =addressId;
		HttpHeaders headers = new HttpHeaders();
		Optional<Address> optional = addressRepository.findById(address);
		if(optional.isPresent()) {
		Library library = libraryMapper.convertLibraryDtoToEntity(libraryDto);
		library.setAddress(optional.get());
		libraryRepository.save(library);
		headers.add("message", "library saved successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
		}else {
		
			throw new LibraryNotFoundException("library not saved");
		}
		}

	@Override
	public ResponseEntity<Void> updateLibrary(LibraryDto libraryDto) {
		HttpHeaders headers = new HttpHeaders();
		Library library = libraryMapper.convertLibraryDtoToEntity(libraryDto);
		Optional<Library> optional = libraryRepository.findById(library.getLibraryId());
		if(optional.isPresent()) {
		Address address = optional.get().getAddress();
			if(address != null) {
				library.setAddress(address);
				libraryRepository.save(library);
				headers.add("message", "library updated successfully");
				return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
				

		   }else {
			  throw new LibraryNotFoundException("library not deleted , address not found");
		   }
		}else {
		throw new LibraryNotFoundException("library not deleted");

		}
	}

	@Override
	public ResponseEntity<Void> deleteLibrary(int libraryId) {
		libraryRepository.deleteById(libraryId);		
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "library deleted successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
		
	}

	@Override
	public ResponseEntity<Library> findLibraryById( int libraryId) {
		HttpHeaders headers = new HttpHeaders();
		Optional<Library> optional = libraryRepository.findById(libraryId);
		if(optional.isPresent()) {
			Library library = optional.get();
			headers.add("message", "library found successfully for this id");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(library);
			
		}else {
		throw new LibraryNotFoundException("library not found for this id");
		}
	}

	@Override
	public ResponseEntity<List<Library>> findAllLibrary() {
		List<Library> libraryList = libraryRepository.findAll();
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "library found successfully for this id");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(libraryList);
		
	}

	@Override
	public ResponseEntity<Optional<Library>> findByLibraryName(String libraryName) {
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "library found by library name successfully");
		Optional<Library> library = libraryRepository.findByLibraryName(libraryName);
		if(library.isPresent()) {
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(library);
		}else {
			throw new LibraryNotFoundException("library not found by library name");
		}
	}

	@Override
	public ResponseEntity<Optional<Library>> findByPhoneNumber(long phoneNumber) {
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "library found by phoneNumber successfully");
		Optional<Library> library = libraryRepository.findByPhoneNumber(phoneNumber);
		if(library.isPresent()) {
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(library);
			}else {
				throw new LibraryNotFoundException("library not found by phone number");
			}
		}
	
	
	
}
