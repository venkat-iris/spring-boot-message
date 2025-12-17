package com.springboot.message.Kfunction;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

import org.hibernate.internal.build.AllowSysOut;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafkaStreams;
import org.springframework.scheduling.quartz.LocalDataSourceJobStore;

import com.springboot.message.dto.CustomerDTO;
import com.springboot.message.entity.Customer;

@Configuration
//@EnableKafkaStreams
public class SpringCloudFunctions {
	
	
	@Bean
	public Supplier<List<University>> getAllUniRecords() {
		
		return () -> {
			List<University> list = new ArrayList<>();
			University u1 = new University(101L,"Dravida Universiy","karnataka",LocalDate.now());
			University u2 = new University(101L,"Dravida Universiy","karnataka",LocalDate.now());
			list.add(u1);
			list.add(u2);
			return list;
		};
	}
	
	@Bean
	public Supplier<String> shwMsg(){
		System.out.println("shwMsg executed");
		return () -> "welccome to spring cloud functions..";
	}
	
	@Bean
	public Function<CustomerDTO, CustomerDTO> receiveNotification(){
		System.out.println("receiveNotification exeucted");
		
		return (s) -> s;
	}
	
	@Bean
	public Consumer<Customer> consumeMessage() {
		
		return (a-> {
			System.out.println(a.getName());
			System.out.println(a.getEmail());
			System.out.println(a.getMobileNumber());
		});
	}
	
	//@Bean
	public Consumer<String> consumeFunction() {
		
		return (a -> 
		{
			System.out.println(a + " :Consumer");
		});
	}
	
	
	
	
}
