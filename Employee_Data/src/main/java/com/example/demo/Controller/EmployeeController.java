
package com.example.demo.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Employee;

@RestController
public class EmployeeController {

    // Temporary ArrayList - Employee data store here
    private List<Employee> employeeList = new ArrayList<>();

    public EmployeeController() {
        // Sample data
        employeeList.add(new Employee(1L, "Pavan", 25, "ppspk7263@gmail.com", 50000));
        employeeList.add(new Employee(2L, "Kalyan", 30, "thippinennipavankalyan@gmail.com", 60000));
        employeeList.add(new Employee(3L, "Raj", 28, "pk4659933@gmail.com", 55000));
    }

    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
        return employeeList;  // ArrayList return చేస్తుంది
    }
}