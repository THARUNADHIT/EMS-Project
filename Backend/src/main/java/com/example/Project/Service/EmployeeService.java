package com.example.Project.Service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.example.Project.Entity.Employee;

public interface EmployeeService {
       
	public ResponseEntity<?> createEmployee(Employee emp);
	public Employee updateEmployee(Long id,Employee emp);
	
	public void deleteEmployee(Long id);
	
	public Employee getEmployeeDetail(Long id);
	public List<Employee> getAllEmployees();
}
