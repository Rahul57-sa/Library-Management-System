package com.lms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;


import com.lms.dto.UserDto;
import com.lms.entity.User;

public interface IUserService {

	public ResponseEntity<Void> saveUser(UserDto userDto , int addressId);
	public ResponseEntity<Void> updateUser(UserDto userDto);
	public ResponseEntity<Void> deleteUser(int userId);
	public ResponseEntity<User> findUserById(int userId);
	public ResponseEntity<List<User>> findAllUser();
	
	public ResponseEntity<Optional<User>> findByUserName(String userName);
	public ResponseEntity<Optional<User>> findByPhoneNumber(long phoneNumber);
	public ResponseEntity<Optional<User>> findByEmail(String email);
}
