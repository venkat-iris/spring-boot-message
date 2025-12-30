package com.springboot.message.services;

import java.util.List;

import com.springboot.message.dto.CustomerDTO;
import com.springboot.message.dto.UniversityDTO;

public interface ICustomerService {
	
	
	public void saveCustRecord(CustomerDTO dto);
	
	public List<UniversityDTO> getAllCustomerList();
	

}
