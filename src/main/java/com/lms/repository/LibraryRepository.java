package com.lms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lms.entity.Library;

public interface LibraryRepository extends JpaRepository<Library, Integer> {

	public Optional<Library> findByLibraryName(String libraryName);
	public Optional<Library> findByPhoneNumber(long phoneNumber);

}
