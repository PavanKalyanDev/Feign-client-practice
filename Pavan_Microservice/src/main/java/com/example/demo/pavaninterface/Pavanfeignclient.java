package com.example.demo.pavaninterface;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.dto.Employee;

@FeignClient(name = "employee-data-wrong")
public interface Pavanfeignclient {
	
	@GetMapping("/employees")
    List<Employee> getAllEmployees();

}
