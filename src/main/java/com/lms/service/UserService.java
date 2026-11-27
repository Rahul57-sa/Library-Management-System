package com.lms.service;

import com.lms.repository.AddressRepository;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.lms.dto.UserDto;
import com.lms.entity.Address;
import com.lms.entity.User;
import com.lms.exception.AddressNotFoundException;
import com.lms.exception.UserNotFoundException;
import com.lms.repository.UserRepository;
import com.lms.util.LibraryMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {
	
	

	private final UserRepository userRepository;
	private final AddressRepository addressRepository;
	
	private final LibraryMapper libraryMapper;

	

	@Override
	public ResponseEntity<Void> saveUser(UserDto userDto , int addressId) {
		HttpHeaders headers = new HttpHeaders();
		User user = libraryMapper.convertUserDtoToEntity(userDto);
		Optional<Address> optional = addressRepository.findById(addressId);
		if(optional.isPresent()) {
			user.setAddress(optional.get());
			userRepository.save(user);
			headers.add("message" , "user saved successfully");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
		}else {
		throw new UserNotFoundException("user not saved");
		}
	}

	@Override
	public ResponseEntity<Void> updateUser(UserDto userDto) {
		HttpHeaders headers = new HttpHeaders();
		User user = libraryMapper.convertUserDtoToEntity(userDto);
		Optional<User> optional = userRepository.findById(user.getUserId());
		if(optional.isPresent()) {
			Address address = optional.get().getAddress();
			if(address != null) {
				user.setAddress(address);
				userRepository.save(user);
				headers.add("message" , "user updated successfully");
				return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
			
			}else {
			throw new UserNotFoundException("user not updated ,address not found");
			}
		}else {
		throw new UserNotFoundException("user not updated");
		}
	}

	@Override
	public ResponseEntity<Void> deleteUser(int userId) {
		userRepository.deleteById(userId);
		HttpHeaders headers = new HttpHeaders();
		headers.add("message" , "user deleted successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
	
	}

	@Override
	public ResponseEntity<User> findUserById(int userId) {
		HttpHeaders headers = new HttpHeaders();
		Optional<User> optional = userRepository.findById(userId);
		if(optional.isPresent()) {
			User user = optional.get();
			headers.add("message" , "user found successfully for id");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(user);
		
		}else {
		throw new UserNotFoundException("user not found for id");
		}
	}

	@Override
	public ResponseEntity<List<User>> findAllUser() {
		HttpHeaders headers = new HttpHeaders();
		List<User> userList = userRepository.findAll() ;
		headers.add("message" , " all user found  successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(userList);
	
	}

	@Override
	public ResponseEntity<Optional<User>> findByUserName(String userName) {
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "user found by user name successfully");
		Optional<User> user = userRepository.findByUserName(userName);
		if(user.isPresent()) {
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(user);
		}else {
			throw new UserNotFoundException("user not found by user name");
		}
	}

	@Override
	public ResponseEntity<Optional<User>> findByPhoneNumber(long phoneNumber) {
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "user found by phone number successfully");
		Optional<User> user = userRepository.findByPhoneNumber(phoneNumber);
		if(user.isPresent()) {
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(user);
		}else {
			throw new UserNotFoundException("user not found by phone number");
		}
	}

	@Override
	public ResponseEntity<Optional<User>> findByEmail(String email) {
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "user found by email successfully");
		Optional<User> user = userRepository.findByEmail(email);
		if(user.isPresent()) {
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(user);
		}else {
			throw new UserNotFoundException("user not found by email");
		}
	}

}
