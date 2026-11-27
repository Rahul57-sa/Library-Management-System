package com.lms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lms.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Integer> {
	
	public Optional<Address> findByHouseNumber(int houseNumber);
	public List<Address> findByArea(String area);
	public List<Address> findByCity(String city);
	public List<Address> findByState(String state);
	public List<Address> findByCountry(String country);
	public List<Address> findByPinCode(long pinCode);
	
}
