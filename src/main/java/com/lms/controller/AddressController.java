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

import com.lms.dto.AddressDto;
import com.lms.entity.Address;
import com.lms.service.IAddressService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/address")
@RequiredArgsConstructor
public class AddressController {

	
	private final IAddressService addressService;

	@Operation(operationId = "CreateAddress" , summary = "adding new address",description = "This REST end point is to create new address")
	@ApiResponses(value = {@ApiResponse(responseCode = "201" , description = "creates address"),
						   @ApiResponse(responseCode = "400" , description = "address not created , invalid data")
	})
	@PostMapping("/addressSave")
	public ResponseEntity<Void> saveAddress(@Valid @RequestBody AddressDto addressDto) {
		return addressService.saveAddress(addressDto);
	}
	
	@Operation(operationId = "UpdateAddress" , summary = "updateing existing address",description = "This REST end point is to update existing address")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "update address"),
			   @ApiResponse(responseCode = "400" , description = "address not updated , invalid data")
	})
	@PutMapping("/addressUpdate")
	public ResponseEntity<Void> updateAddress(@Valid @RequestBody AddressDto addressDto) {
		return addressService.updateAddress(addressDto);
	}
	
	@Operation(operationId = "DeleteAddress" , summary = "deleteing existing address",description = "This REST end point is to delete existing address based on address id")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "delete address"),
			   @ApiResponse(responseCode = "404" , description = "address not deleted , address not founded ")
	})
	@DeleteMapping("/addressDelete/addressId/{addressId}")
	public ResponseEntity<Void> deleteAddress(@Valid @PathVariable("addressId") int addressId) {
		return addressService.deleteAddress(addressId);
	}
	
	
	@Operation(operationId = "FetchAddress" , summary = "fetch one address" , description = "This REST end point is used to fetch one address based on address id")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200" , description = "Fetching address using address id and return address entity"),
			@ApiResponse(responseCode = "404" , description = "Address not found for this id")
			
	})
	@GetMapping("/getAddress/addressId/{addressId}")
	public ResponseEntity<Address> findAddressById(@Valid @PathVariable("addressId")  int addressId) {
		return addressService.findAddressById(addressId);
	}
	
	@Operation(operationId = "FetchAllAddress" , summary = "fetch all address" , description = "This REST end point is used to fetch all address")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200" , description = "Fetching all address and return address entities"),
			@ApiResponse(responseCode = "404" , description = "Addresses not found")
			
	})
	@GetMapping("/getAllAddress")
	public ResponseEntity<List<Address>> findAllAddress() {
		return addressService.findAllAddress();
	}
	
	@Operation(operationId = "FetchAddress" , summary = "Fetch existing address",description = "This REST end point is fetch existing address based on house number")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "Fetching address using house number and return address entity"),
			   @ApiResponse(responseCode = "404" , description = "address not found for this house number")
	})
	@GetMapping("/getByHouseNumber/houseNumber/{houseNumber}")
	public ResponseEntity<Optional<Address>> findByHouseNumber(@Valid @PathVariable("houseNumber") int houseNumber){
		return addressService.findByHouseNumber(houseNumber);
	}
	
	@Operation(operationId = "FetchAddress" , summary = "Fetch all existing address",description = "This REST end point is fetch all existing address based on area")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "Fetching all address using area and return address entities"),
			   @ApiResponse(responseCode = "404" , description = "address not found for this area")
	})
	@GetMapping("/getByArea/area/{area}")
	public ResponseEntity<List<Address>> findByArea(@Valid @PathVariable("area") String area){
		return addressService.findByArea(area);
	}
	
	@Operation(operationId = "FetchAddress" , summary = "Fetch all existing address",description = "This REST end point is fetch all existing address based on city")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "Fetching all address using  city and return address entities"),
			   @ApiResponse(responseCode = "404" , description = "address not found for this city")
	})
	@GetMapping("/getByCity/city/{city}")
	public ResponseEntity<List<Address>> findByCity(@Valid @PathVariable("city") String city){
		return addressService.findByCity(city);
	}
	
	@Operation(operationId = "FetchAddress" , summary = "Fetch all existing address",description = "This REST end point is fetch all existing address based on state")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "Fetching all address using state and return address entities"),
			   @ApiResponse(responseCode = "404" , description = "address not found for this state")
	})
	@GetMapping("/getByState/state/{state}")
	public ResponseEntity<List<Address>> findByState(@Valid @PathVariable("state") String state){
		return addressService.findByState(state);
	}
	
	@Operation(operationId = "FetchAddress" , summary = "Fetch all existing address",description = "This REST end point is fetch all existing address based on country")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "Fetching all address using country and return address entities"),
			   @ApiResponse(responseCode = "404" , description = "address not found for this country")
	})
	@GetMapping("/getByCountry/country/{country}")
	public ResponseEntity<List<Address>> findByCountry(@Valid @PathVariable("country") String country){
		return addressService.findByCountry(country);
	}
	
	@Operation(operationId = "FetchAddress" , summary = "Fetch all existing address",description = "This REST end point is fetch all existing address based on pincode")
	@ApiResponses(value = {@ApiResponse(responseCode = "200" , description = "Fetching all address using pincode and return address entities"),
			   @ApiResponse(responseCode = "404" , description = "address not found for this pincode")
	})
	@GetMapping("/getByPinCode/pinCode/{pinCode}")
	public ResponseEntity<List<Address>> findByPinCode(@Valid @PathVariable("pinCode") long pinCode){
		return addressService.findByPinCode(pinCode);
	}
	
}
