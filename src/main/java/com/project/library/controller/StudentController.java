package com.project.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.project.library.dtos.CreateStudentRequest;
import com.project.library.model.Student;
import com.project.library.repository.StudentRepository;
import com.project.library.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class StudentController {

	@Autowired
	StudentService studentService;
	
	
	@PostMapping("/student/save")
	public Student saveStudent(@Valid @RequestBody CreateStudentRequest createStudentRequest) {
		
		return studentService.create(createStudentRequest);
	}
	
}
