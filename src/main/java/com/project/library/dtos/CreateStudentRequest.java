package com.project.library.dtos;

import com.project.library.model.Department;
import com.project.library.model.Student;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateStudentRequest {
	
	@NotBlank
	private String name;
	
	@NotNull
	private String rollNumber;
	
	@NotBlank
	@Email
	private String email;
	
	private String country;

	@NotNull
	private Department department;
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRollNumber() {
		return rollNumber;
	}

	public void setRollNumber(String rollNumber) {
		this.rollNumber = rollNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}
	
	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public Student createStudent() {
		Student student= new Student();
		student.setName(this.name);
		student.setRollNumber(this.rollNumber);
		student.setCountry(this.country);
		student.setDeparment(this.department);
		student.setEmail(this.email);
		return student;
	}

}
