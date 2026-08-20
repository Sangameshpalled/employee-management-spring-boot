package com.example.employeemanagement.controller;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

@RestController
public class FindEmployeeById {

    private final EmployeeRepository employeeRepository;

    public FindEmployeeById(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping("/employees/{id}")
    public Employee findEmployeeById(@PathVariable Integer id) {

        return employeeRepository.findById(id).orElse(null);
    }
}