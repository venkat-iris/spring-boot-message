package com.springboot.message.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
@Schema(description = "this schema represent the account details of customer savings",
		name = "Accounts"
		)
public class AccountsDTO {

	
	@NotNull(message="Name should not be null")
	@Schema(description = "this schema represent the account accountNumber",
	name = "accountNumber"
	)
	private Long accountNumber;
	
	@NotNull(message="Name should not be null")
	@Schema(description = "this schema represent the account accountType ",
	name = "accountType"
	)
	private String accountType;
	
	
	@NotNull(message="Name should not be null")
	@Schema(description = "this schema represent the account branch address",
	name = "branchAddress"
	)
	private String branchAddress;
}
