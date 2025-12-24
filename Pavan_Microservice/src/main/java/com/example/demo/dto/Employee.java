
package com.example.demo.dto;

import lombok.Data;

@Data
public class Employee {
    private Long id;
    private String name;
    private int age;
    private String email;
    private double salary;
}