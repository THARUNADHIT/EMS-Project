package com.example.Project.Service.ServiceImp;

import org.springframework.stereotype.Service;

import com.example.Project.Repository.EmployeeRepository;
import com.example.Project.Service.EmployeeService;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.example.Project.Entity.Employee;
import com.example.Project.Exception.UserNotFoundException;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	public EmployeeRepository empRepo;
      
	public ResponseEntity<?> createEmployee(Employee emp){
		Employee employee = empRepo.save(emp);
		return ResponseEntity.ok(employee);
		
	}
	
	public Employee updateEmployee(Long id, Employee emp){
		Employee user = empRepo.findById(id)
				                 .orElseThrow(()->new UserNotFoundException("User with id: "+id+" not found"));
		
		user.setName(emp.getName());
		user.setEmail(emp.getEmail());
		user.setPassword(emp.getPassword());
		
		
		return empRepo.save(user);
	}
	
	public void deleteEmployee(Long id) {
		Employee emp = empRepo.findById(id).orElseThrow(()-> new UserNotFoundException("User with id: "+id+" not found"));
		empRepo.deleteById(emp.getId());
		
	}
	
	
	public Employee getEmployeeDetail(Long id) {
		Employee emp = empRepo.findById(id).orElseThrow(()-> new UserNotFoundException("User with id: "+id+" not found"));
		return emp;
		
	}
	
	
	public List<Employee> getAllEmployees(){
		List<Employee> lst = empRepo.findAll();
		return lst;
	}
}


