package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.Employee;
import com.example.demo.pavaninterface.Pavanfeignclient;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class PavanService {
	  @Autowired
	    private Pavanfeignclient pavanClient;
	  
	  @Autowired
	    private Emailservice Emailservices;
	  
	  @CircuitBreaker(
		        name = "employeeServiceCB",
		        fallbackMethod = "employeeFallback"
		    )
	  public List<Employee> getEmployees() {
	        System.out.println("Fetching employees via Feign...");
	        return pavanClient.getAllEmployees();
	
	  }
	  
	  
	  public double getTotalSalary() {
	        System.out.println("Calculating total salary...");
	        return  getEmployees()
	                          .stream()
	                          .mapToDouble(Employee::getSalary)
	                          .sum();
	    }
	  

	    // Fallback method
	    public List<Employee> employeeFallback(Throwable ex) {
	        System.out.println("Employee service DOWN: " + ex.getMessage());
	        return new ArrayList<>(); // safe fallback
	    }
	    
	    public List<String> getEmails() {
	        return getEmployees()
	                .stream()
	                .map(Employee::getEmail)
	                .toList();
	    }
	    public void sendWelcomeEmails() {
	        List<String> emails = getEmails();
	        Emailservices.welcomepavan(emails);
	    }

}
