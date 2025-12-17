package com.springboot.message.Kcloudstream;

import java.util.function.Consumer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.springboot.message.dto.CustomerDTO;

@Configuration
public class MessageCloudStreams {

	@Bean
	public Consumer<CustomerDTO> sendCustomerTO() {
		
		return (cust)-> {
			System.out.println(cust.getName());
			System.out.println(cust.getEmail());
			System.out.println(cust.getMobileNumber());
		};  
	}
	
}
