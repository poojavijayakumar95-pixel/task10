package com.example.employee.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.employee.repository.EmployeeRepository;
import com.example.employee.model.Employee;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    // CREATE
    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    // READ ALL
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // READ BY ID
    public Optional<Employee> getEmployeeById(String id) {
        return repository.findById(id);
    }

    // UPDATE
    public Employee updateEmployee(String id, Employee updatedEmployee) {
        return repository.findById(id).map(emp -> {
            emp.setEmployeeName(updatedEmployee.getEmployeeName());
            emp.setEmployeeEmail(updatedEmployee.getEmployeeEmail());
            emp.setLocation(updatedEmployee.getLocation());
            return repository.save(emp);
        }).orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    // DELETE
    public void deleteEmployee(String id) {
        repository.deleteById(id);
    }
}
