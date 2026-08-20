package com.example.employeemanagement.controller;

import com.example.employeemanagement.repository.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class DeleteEmployee {

    private final EmployeeRepository employeeRepository;

    public DeleteEmployee(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Integer id) {

        if (employeeRepository.existsById(id)) {

            employeeRepository.deleteById(id);

            return ResponseEntity.ok("Employee deleted successfully");
        }

        return ResponseEntity.notFound().build();
    }
}