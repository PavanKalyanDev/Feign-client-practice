package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Employee;
import com.example.demo.service.PavanService;
@RestController
@RequestMapping("/pavan")
public class PavanController {
@Autowired
	private PavanService pavanservice;

 

@GetMapping("/employees")
public List<Employee> getemployeeinfo() {
	return pavanservice.getEmployees();
}

@GetMapping("/employees6")
public List<String> getemails() {
	return pavanservice.getEmails();
}
@GetMapping("/send-emails")
public String sendEmails() {
	pavanservice.sendWelcomeEmails();
    return "Emails sent successfully";
}


	
}
