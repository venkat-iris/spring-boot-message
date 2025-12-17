package com.springboot.message.clients;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import com.springboot.message.dto.UniversityDTO;

@FeignClient(value = "jpa",url = "http://localhost:9393/")
public interface JpaFeignClient {
	
	@GetMapping("/uni/all")
	public ResponseEntity<List<UniversityDTO>> gatAllUniRecords();

}
