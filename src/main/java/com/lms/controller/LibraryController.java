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

import com.lms.dto.LibraryDto;
import com.lms.entity.Library;
import com.lms.service.ILibraryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/library")
public class LibraryController {
	
	private final ILibraryService libraryService;

	
	@Operation(operationId = "CreateLibrary" , summary = "adding new library",description = "This REST end point is to create new library based on address id")
	@ApiResponses(value = {@ApiResponse(responseCode = "201" , description = "creates library based on address id"),
						   @ApiResponse(responseCode = "400" , description = "library not created , invalid data")
	})
	@PostMapping("/librarySave/addressId/{addressId}")
	public ResponseEntity<Void> saveLibrary(@Valid @RequestBody LibraryDto libraryDto ,@Valid @PathVariable("addressId")  int addressId) {
		
		return libraryService.saveLibrary(libraryDto ,  addressId);
	}

	@Operation(operationId = "UpdateLibrary" , summary = "updateing existing library",description = "This REST end point is to update existing library")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "update library"),
			   @ApiResponse(responseCode = "400" , description = "library not updated , invalid data")
	})
	@PutMapping("/libraryUpdate")
	public ResponseEntity<Void> updateLibrary(@Valid @RequestBody LibraryDto libraryDto) {
		return libraryService.updateLibrary(libraryDto);
	}
	
	@Operation(operationId = "DeleteLibrary" , summary = "deleteing existing library",description = "This REST end point is to delete existing library based on library id")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "delete library based on library id"),
			   @ApiResponse(responseCode = "404" , description = "library not deleted , library not founded ")
	})
	@DeleteMapping("/libraryDelete/libraryId/{libraryId}")
	public ResponseEntity<Void> deleteLibrary(@Valid @PathVariable("libraryId")  int libraryId) {
		return libraryService.deleteLibrary(libraryId);
	}
	
	@Operation(operationId = "FetchLibrary" , summary = "fetch one Library" , description = "This REST end point is used to fetch one library based on library id")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200" , description = "Fetching library using library id and return library entity"),
			@ApiResponse(responseCode = "404" , description = "Library not found for this id")
			
	})
	@GetMapping("/getLibraryById/libraryId/{libraryId}")
	public ResponseEntity<Library> findLibraryById(@Valid @PathVariable("libraryId") int libraryId) {
		return libraryService.findLibraryById(libraryId);
	}
	
	@Operation(operationId = "FetchAllLibraries" , summary = "fetch all libraries" , description = "This REST end point is used to fetch all libraries")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200" , description = "Fetching all libraries and return library entities"),
			@ApiResponse(responseCode = "404" , description = "libraries not found")
			
	})
	@GetMapping("/getAllLibrary")
	public ResponseEntity<List<Library>> findAllLibrary() {
		return libraryService.findAllLibrary();
	}
	
	@Operation(operationId = "FetchLibrary" , summary = "Fetch existing library",description = "This REST end point is fetch existing library based on library name")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "Fetching library using library name and return library entity"),
			   @ApiResponse(responseCode = "404" , description = "library not found for this library name")
	})
	@GetMapping("/getByLibraryName/libraryName/{libraryName}")
	public ResponseEntity<Optional<Library>> findByLibraryName(@Valid @PathVariable("libraryName") String libraryName){
		return libraryService.findByLibraryName(libraryName);
	}
	
	@Operation(operationId = "FetchLibrary" , summary = "Fetch existing library",description = "This REST end point is fetch existing library based on library phone number")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "Fetching library using library phone number and return library entity"),
			   @ApiResponse(responseCode = "404" , description = "library not found for this library phone number")
	})
	@GetMapping("/getByPhoneNumber/phoneNumber/{phoneNumber}")
	public ResponseEntity<Optional<Library>> findByPhoneNumber(@Valid @PathVariable("phoneNumber") long phoneNumber){
		return libraryService.findByPhoneNumber(phoneNumber);
	}

}
