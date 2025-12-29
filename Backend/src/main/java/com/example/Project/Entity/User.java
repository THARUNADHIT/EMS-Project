package com.example.Project.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class User {
	
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private long id;
	private String name;
	private String dept;
	
	
	//it will create column named "user_id" as a foreign key
	//ensures emp_id column have unique value
	//It will take Employee entity @Id as reference automatically
	//One to one can have foreign key on any side
	@OneToOne
	@JoinColumn(name="emp_id", unique=true)
	private Employee emp;
	
	public User() {}
	
	public User(long id, String name, String dept) {
		this.id = id;
		this.name = name;
		this.dept = dept;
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
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}

}
