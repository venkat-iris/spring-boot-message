package com.springboot.message.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.message.clients.JpaFeignClient;
import com.springboot.message.constants.CustomerConstants;
import com.springboot.message.dto.CustomerDTO;
import com.springboot.message.dto.ResponseDTO;
import com.springboot.message.dto.SirikiDTO;
import com.springboot.message.dto.UniversityDTO;
import com.springboot.message.services.CustomerService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.links.Link;
import io.swagger.v3.oas.annotations.media.Content;
//import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping(path = "/cust", produces = MediaType.APPLICATION_JSON_VALUE)
@Validated
@Tag(name = "Customer",
	 description = "represent the customer api end points" 
		)
public class CustomerController {

	@Autowired
	private CustomerService service;
	
	@Autowired
	private SirikiDTO si;
	
	@Autowired
	private Environment env;
	
	//@Value("${build.version}")
	private String buildVersion;
	
	
	@Operation(summary = "Get the build version information",
			   description = "spring boot message repository build version information"
			)
	@ApiResponse(description = "Returns the build version",
				responseCode = "200",
				content = @Content(mediaType = "Application/JSON")
			)
	
	@GetMapping("/siriki")
	public ResponseEntity<SirikiDTO> getBuildVersion() {
		
		//String bal = System.getenv("BANK_BALENCE");
		//String bal = env.getRequiredProperty("MAVEN_HOME");
		return ResponseEntity.status(HttpStatus.OK).body(si);
	}
	
	
	
	
	@Operation(summary ="Post the customer record to database", 
				description = "this operation represet saving the customer record",
				method = "Post"
				//parameters = @Parameter()
			)
	@ApiResponse(description = "This operation response the status code and status message to represent the customer record",
				content = @Content(mediaType = "APPLICATION/JSON"),
				responseCode = "201",
				links = @Link(name = "Response status",
							  operationRef = "www.chatGPT.com"
						)
			)
	
	@PostMapping("/record")
	public ResponseEntity<ResponseDTO> saveCustomer(@Valid @RequestBody CustomerDTO customer){
		
		service.saveCustRecord(customer);
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(CustomerConstants.STATUS_201,CustomerConstants.MESSAGE_201), HttpStatus.CREATED);
		
	}
	
	@Autowired
	private JpaFeignClient client;
	
	@GetMapping("/getAllUniList")
	public ResponseEntity<List<UniversityDTO>> getAllUniversityInfo() {
		ResponseEntity<List<UniversityDTO>> response = client.gatAllUniRecords();
	return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(response.getBody());
	
	}
}
