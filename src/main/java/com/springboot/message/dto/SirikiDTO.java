package com.springboot.message.dto;

import org.springframework.boot.context.properties.ConfigurationProperties;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@ConfigurationProperties(prefix = "siriki")
@Schema(description = "this schema represent the information about the Siriki ",
		name = "Siriki"
		)
public class SirikiDTO {
	
	@Schema(description = "this schema property represent the information about the Siriki name ",
			name = "name",
			example = "name: venkat"
			)
	private String name;
	
	
	@Schema(description = "this schema property represent the information about the Siriki education ",
			name = "education",
			example = "education: mca"
			)
	private String education;
	
	@Schema(description = "this schema property represent the information about the siriki Job ",
			name = "Job",
			example = "job: software"
			)
	private String job;  

}
