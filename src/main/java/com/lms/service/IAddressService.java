package com.lms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.lms.dto.AddressDto;
import com.lms.entity.Address;

public interface IAddressService {

	public ResponseEntity<Void> saveAddress(AddressDto addressDto);
	public ResponseEntity<Void> updateAddress(AddressDto addressDto);
	public ResponseEntity<Void> deleteAddress(int addressId);
	public ResponseEntity<Address> findAddressById(int addressId);
	public ResponseEntity<List<Address>> findAllAddress();
	
	public ResponseEntity<Optional<Address>> findByHouseNumber(int houseNumber);
	public ResponseEntity<List<Address>> findByArea(String area);
	public ResponseEntity<List<Address>> findByCity(String city);
	public ResponseEntity<List<Address>> findByState(String state);
	public ResponseEntity<List<Address>> findByCountry(String country);
	public ResponseEntity<List<Address>> findByPinCode(long pinCode);
}
