package com.springboot.message.dto;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data @AllArgsConstructor
@Schema(name="ErrorDetails",
		description = "this schema represents error details"
		)
public class ErrorMessage {

	@Schema(name="pathAPI",
			description = "this schema represents error pathAPI"
			)
	private String pathAPI;
	
	@Schema(name="errorCode",
			description = "this schema represents errorCode"
			)
	private String errorCode;
	
	@Schema(name="errorMessage",
			description = "this schema represents errorMessage"
			)
	private String errorMessage;
	
	@Schema(name="errorDateTime",
			description = "this schema represents errorDateTime"
			)
	private LocalDateTime errorDateTime;
	
}
