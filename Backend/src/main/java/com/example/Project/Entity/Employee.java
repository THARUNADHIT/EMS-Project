package com.example.Project.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

;

@Entity
public class Employee {
	
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private long id;
	private String name;
	private String password;
	private String email;
	
	
	
	//mappedBy-> References parent entity instance
	//casecade -> Save user entity profile
//	@OneToOne(mappedBy = "emp", cascade=CascadeType.ALL )
//	private User user;
	
//	@OneToMany(mappedBy= "emp", cascade =CascadeType.ALL)
//	private List<Task> tasks = new ArrayList<>();
	
	
//	Think of Hibernate like this 👇

//	“First I create an empty object,
//	then I fill it with database values.”
	
//	Without an empty constructor → Hibernate is stuck 🚫
	public Employee() {}
	public Employee(long id, String name, String email, String password) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	

    
    
}
