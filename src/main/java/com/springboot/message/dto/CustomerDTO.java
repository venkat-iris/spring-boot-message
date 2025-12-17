package com.springboot.message.dto;

import org.hibernate.validator.constraints.Length;

import io.swagger.v3.oas.annotations.StringToClassMapItem;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
@Schema(description = "this schema represent the customer details",
name = "Customer"
//examples = {"name: venkat",
			//"email: venkat@gmail.com",
			//"mobileNumber: 98765689"}
)
public class CustomerDTO {
	
	
	@NotNull(message="Name should not be null")
	@Length(min=2, max=7, message="Name length should between 2 to 7 chars")
	@Schema(description = "this schema represent the customer name",
	name = "name",
	example = "venkat"
	)
	private String name;
	
	@NotNull(message="email should not be null")
	@Email(message="email should follw proper format")
	@Schema(description = "this schema represent the customer email",
	name = "email",
	example = "venkat@gmail.com"
	)
	private String email;
	
	@NotNull
	//@Pattern(regexp = "")
	@Schema(description = "this schema represent the customer mobile number",
	name = "MobileNumber",
	example = "985654825"
	)
	private Integer mobileNumber;

	
	
}
