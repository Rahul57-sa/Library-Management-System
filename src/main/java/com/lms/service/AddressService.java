package com.lms.service;


import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.lms.dto.AddressDto;
import com.lms.entity.Address;
import com.lms.exception.AddressNotFoundException;
import com.lms.repository.AddressRepository;
import com.lms.util.LibraryMapper;

import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class AddressService implements IAddressService {

	private final AddressRepository addressRepositoty;
	private final LibraryMapper libraryMapper;
	
	@Override
	public ResponseEntity<Void> saveAddress(AddressDto addressDto) {
	Address address = libraryMapper.convertAddressDtoToEntity(addressDto);
	 addressRepositoty.save(address);
	 HttpHeaders headers = new HttpHeaders();
	 headers.add("message", "address saved Successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
	}

	@Override
	public ResponseEntity<Void> updateAddress(AddressDto addressDto) {
		Address address = libraryMapper.convertAddressDtoToEntity(addressDto);
		 addressRepositoty.save(address);
		 HttpHeaders headers = new HttpHeaders();
		 headers.add("message", "address updated Successfully");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
			}

	@Override
	public ResponseEntity<Void> deleteAddress(int addressId) {
		 addressRepositoty.deleteById(addressId);
		 HttpHeaders headers = new HttpHeaders();
		 headers.add("message", "address deleted Successfully");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
	}

	@Override
	public ResponseEntity<Address> findAddressById(int addressId) {
		Optional<Address> optional = addressRepositoty.findById(addressId);
		HttpHeaders headers = new HttpHeaders();
		if(optional.isPresent()) {
			Address address = optional.get();
			headers.add("message", "addresss found successfully for this id");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(address);
		}else {
		throw new AddressNotFoundException("address not found for this id");
		}
	}

	@Override
	public ResponseEntity<List<Address>> findAllAddress() {
		List<Address> listAddress = addressRepositoty.findAll();
		 HttpHeaders headers = new HttpHeaders();
		 headers.add("message", " all address found Successfully");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(listAddress);
		
	}

	@Override
	public ResponseEntity<Optional<Address>> findByHouseNumber(int houseNumber) {
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "address found by houseNumber successfully");
		Optional<Address> listAddress = addressRepositoty.findByHouseNumber(houseNumber);
		if(listAddress != null) {
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(listAddress);
		}else {
		 throw new AddressNotFoundException("address not found by houseNumber");
		}
	}

	@Override
	public ResponseEntity<List<Address>> findByArea(String area) {
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "address found by area successfully");
		List<Address> listAddress = addressRepositoty.findByArea(area);
		if(listAddress != null) {
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(listAddress);
		}else {
			throw new AddressNotFoundException("address not found by area");
		}
	}

	@Override
	public ResponseEntity<List<Address>> findByCity(String city) {
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "address found by city successfully");
		List<Address> listAddress = addressRepositoty.findByCity(city);
		if(listAddress != null) {
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(listAddress);
		}else {
			throw new AddressNotFoundException("address not found by city");
		}
	}

	@Override
	public ResponseEntity<List<Address>> findByState(String state) {
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "address found by state successfully");
		List<Address> listAddress = addressRepositoty.findByState(state);
		if(listAddress != null) {
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(listAddress);
		}else {
			throw new AddressNotFoundException("address not found by state");
		}
	}

	@Override
	public ResponseEntity<List<Address>> findByCountry(String country) {
		HttpHeaders headers = new HttpHeaders();
		headers.add("message" , "address found by country successfully");
		List<Address> listAddress = addressRepositoty.findByCountry(country);
		if(listAddress != null) {
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(listAddress);
		}else {
			throw new AddressNotFoundException("address not found by country");
		}
	}

	@Override
	public ResponseEntity<List<Address>> findByPinCode(long pinCode) {
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "address found by pincode successfully");
		List<Address> listAddress = addressRepositoty.findByPinCode(pinCode);
		if(listAddress != null) {
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(listAddress);
		}else {
			throw new AddressNotFoundException("address not found by pinCode");
		}
		}

}
