package com.lms.dto;

import java.time.LocalDateTime;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class BookDto {

	private Integer bookId;
	@NotBlank(message = "title should not be empty")
	@NotNull(message ="title should not be null")
	private String title;
	@NotBlank(message = "author name should not be empty")
	@NotNull(message = "author name should not be null")
	@Size(min=3 , max = 20)
	private String author;	
	private String category;
	private int copies;
	private LocalDateTime borrowTime;
	private LocalDateTime returnTime;

}
