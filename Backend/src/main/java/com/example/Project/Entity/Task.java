package com.example.Project.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Task {
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private long id;
	private String taskName;
	
	//Foreign key is always on the many side
	@ManyToOne
	@JoinColumn(name="emp_id")
	private Employee emp;
	
	public Task() {}
	public Task(long id, String taskName) {
		this.id = id;
		this.taskName = taskName;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getTaskName() {
		return taskName;
	}
	public void setTaskName(String taskName) {
		this.taskName = taskName;
	}
	
	

}
