package com.example.Project.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Project.Service.EmployeeService;
import com.example.Project.Entity.Employee;


@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("api/employee")
public class Controller {
	
	@Autowired
	public EmployeeService empService;
	
	@GetMapping("/data")
	public String getData() {
		return "Welcome";
	}
	
	@GetMapping("/users")
	public List<Employee> getAllEmployee(){
		List<Employee> lst = empService.getAllEmployees();
		return lst;
	}
	
	@PostMapping
	public ResponseEntity<?> createEmployee(@RequestBody Employee employee){
		ResponseEntity re = empService.createEmployee(employee);
		return re;
		
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> updateEmployee(@PathVariable Long id, @RequestBody Employee emp){
		Employee user = empService.updateEmployee(id, emp);
		return ResponseEntity.ok(user);	
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteEmployee(@PathVariable Long id){
	    System.out.println(id); 
		empService.deleteEmployee(id);
		return ResponseEntity.ok("The selected user is deleted");
	}
	
	@GetMapping("/employee/{id}")
	public Employee getEmployeeDetail(@PathVariable Long id) {
		Employee emp = empService.getEmployeeDetail(id);
		return emp;
	}
	
	

}
