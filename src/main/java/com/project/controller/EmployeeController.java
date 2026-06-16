package com.project.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.model.Employee;
import com.project.repository.EmployeeRepository;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin("*")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @PostMapping("/add")
    public Map<String, String> addEmployee(@RequestBody Employee employee) {
        Map<String, String> response = new HashMap<>();

        if (employee.getName() == null || employee.getName().isEmpty()) {
            response.put("message", "Employee name is required");
            return response;
        }

        if (employee.getEmail() == null || employee.getEmail().isEmpty()) {
            response.put("message", "Employee email is required");
            return response;
        }

        employeeRepository.save(employee);
        response.put("message", "Employee added successfully");

        return response;
    }

    @GetMapping("/all")
    public Object getAllEmployees() {
        return employeeRepository.findAll();
    }

    @PutMapping("/update/{id}")
    public Map<String, String> updateEmployee(@PathVariable Long id, @RequestBody Employee newEmployee) {
        Map<String, String> response = new HashMap<>();

        Employee employee = employeeRepository.findById(id).orElse(null);

        if (employee == null) {
            response.put("message", "Employee not found");
            return response;
        }

        employee.setName(newEmployee.getName());
        employee.setEmail(newEmployee.getEmail());
        employee.setDepartment(newEmployee.getDepartment());
        employee.setDesignation(newEmployee.getDesignation());
        employee.setSalary(newEmployee.getSalary());
        employee.setPhone(newEmployee.getPhone());

        employeeRepository.save(employee);

        response.put("message", "Employee updated successfully");
        return response;
    }

    @DeleteMapping("/delete/{id}")
    public Map<String, String> deleteEmployee(@PathVariable Long id) {
        Map<String, String> response = new HashMap<>();

        employeeRepository.deleteById(id);

        response.put("message", "Employee deleted successfully");
        return response;
    }
}