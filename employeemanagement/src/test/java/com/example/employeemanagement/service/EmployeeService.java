package com.example.employeemanagement.service;

import com.example.employeemanagement.entity.Employee;
import java.util.List;

public interface EmployeeService {
    Employee saveEmployee(Employee employee);
    List<Employee> getAllEmployees();
    Employee getEmployeeById(Long id);   // 👈 must exist
    Employee updateEmployee(Long id, Employee employee);  // 👈 must exist
    void deleteEmployee(Long id);   // 👈 must exist
}

