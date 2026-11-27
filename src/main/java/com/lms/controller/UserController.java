package com.lms.controller;

import com.lms.service.IUserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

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
import com.lms.dto.UserDto;
import com.lms.entity.User;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

	private final IUserService userServices;

	@Operation(operationId = "CreateUser" , summary = "adding new user",description = "This REST end point is to create new user based on addressId")
	@ApiResponses(value = {@ApiResponse(responseCode = "201" , description = "creates user based on addressId"),
						   @ApiResponse(responseCode = "400" , description = "user not created , invalid data")
	})
	@PostMapping("/saveUser/addressId/{addressId}")
	public ResponseEntity<Void> saveUser(@Valid @RequestBody UserDto userDto ,@Valid @PathVariable("addressId") int addressId) {
		return userServices.saveUser(userDto , addressId);
	}
	
	@Operation(operationId = "UpdateUser" , summary = "updateing existing user",description = "This REST end point is to update existing user")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "update user"),
			   @ApiResponse(responseCode = "400" , description = "user not updated , invalid data")
	})
	@PutMapping("/updateUser")
	public ResponseEntity<Void> updateUser(@Valid @RequestBody UserDto userDto) {
		return userServices.updateUser(userDto);
	}
	
	@Operation(operationId = "DeleteUser" , summary = "deleteing existing user",description = "This REST end point is to delete existing user based on user id")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "delete user"),
			   @ApiResponse(responseCode = "404" , description = "user not deleted , user not founded ")
	})
	@DeleteMapping("/deleteUser/userId/{userId}")
	public ResponseEntity<Void> deleteUser(@Valid @PathVariable("userId") int userId) {
		return userServices.deleteUser(userId);
	}
	
	@Operation(operationId = "FetchUser" , summary = "fetch one user" , description = "This REST end point is used to fetch one user based on user id")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200" , description = "Fetching user using user id and return user entity"),
			@ApiResponse(responseCode = "404" , description = "user not found for this id")
			
	})
	@GetMapping("/findUserById/userId/{userId}")
	public ResponseEntity<User> findUserById(@Valid @PathVariable("userId") int userId) {
		return userServices.findUserById(userId);
	}
	
	@Operation(operationId = "FetchAllUsers" , summary = "fetch all Users" , description = "This REST end point is used to fetch all Users")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200" , description = "Fetching all Users and return User entities"),
			@ApiResponse(responseCode = "404" , description = "Users not found")
			
	})
	@GetMapping("/findAllUser")
	public ResponseEntity<List<User>> findAllUser(){
		return userServices.findAllUser();
	}
	
	@Operation(operationId = "FetchUser" , summary = "Fetch existing user",description = "This REST end point is fetch existing user based on username")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "Fetching user using username and return user entity"),
			   @ApiResponse(responseCode = "404" , description = "user not found for this user name")
	})
	@GetMapping("/findByUserName/userName/{userName}")
	public ResponseEntity<Optional<User>> findByUserName(@Valid @PathVariable("userName") String userName){
		return userServices.findByUserName(userName);
	}


	@Operation(operationId = "FetchUser" , summary = "Fetch existing user",description = "This REST end point is fetch existing user based on phone number")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "Fetching user using phone number and return user entity"),
			   @ApiResponse(responseCode = "404" , description = "user not found for this phone number")
	})
	@GetMapping("/findByPhoneNumber/phoneNumber/{phoneNumber}")
	public ResponseEntity<Optional<User>> findByPhoneNumber(@Valid @PathVariable("phoneNumber") long phoneNumber){
		return userServices.findByPhoneNumber(phoneNumber);
	}


	@Operation(operationId = "FetchUser" , summary = "Fetch existing user",description = "This REST end point is fetch existing user based on email")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "Fetching user using email and return user entity"),
			   @ApiResponse(responseCode = "404" , description = "user not found for this email")
	})
	@GetMapping("/findByEmail/email/{email}")
	public ResponseEntity<Optional<User>> findByEmail(@Valid @PathVariable("email") String email){
		return  userServices.findByEmail(email);
	}
}
