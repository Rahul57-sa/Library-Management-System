package com.lms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


import com.lms.entity.User;

public interface UserRepository  extends JpaRepository<User ,Integer>{
	
	public Optional<User> findByUserName(String userName);
	public Optional<User> findByPhoneNumber(long phoneNumber);
	public Optional<User> findByEmail(String email);
}
