package com.lms.dto;




import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class AddressDto {

	private Integer addressId;
	@Min(value = 1 , message = "house number should be above 1")
	private int houseNumber;
	@NotBlank(message="area should not be empty")
	private String area;
	@NotNull(message="city cannot be null")
	private String city;
	private String state;
	private String country;
	@Digits(integer=6,fraction=0)
	private long pinCode;

	
}
