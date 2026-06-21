package com.project.library.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.library.dtos.CreateStudentRequest;
import com.project.library.model.Student;
import com.project.library.repository.StudentRepository;
@Service
public class StudentService {
	
	@Autowired
	StudentRepository studentRepository;
	
	public Student create(CreateStudentRequest createStudentRequest) {
		Student student=createStudentRequest.createStudent();
		return this.studentRepository.save(student);
	}
	
	public Student findById(Integer studentId) {
		return this.studentRepository.findById(studentId).orElse(null);
	}

}
