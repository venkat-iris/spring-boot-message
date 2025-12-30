package com.springboot.message.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
@Schema(name = "Response",
		description = "Response details"
		)
public class ResponseDTO {

	//private String api;
	
	@Schema(name = "StatusCode",
			description = "StatusCode details"
			)
	private String statusCode;
	
	@Schema(name = "StatusMessage",
			description = "Status Message details"
			)
	private String statusMessage;
}
