package com.springboot.message.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class UniversityDTO {
	
	private Long uId;
	private String uName;
	private String location;
	private LocalDate startDate;

}
