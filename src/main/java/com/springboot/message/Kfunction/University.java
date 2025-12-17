package com.springboot.message.Kfunction;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class University {

		private Long uId;
		
		private String uName;
		
		private String location;
	
		private LocalDate startDate;
	
}
