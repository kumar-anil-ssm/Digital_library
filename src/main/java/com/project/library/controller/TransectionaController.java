package com.project.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.project.library.service.StudentService;
import com.project.library.service.TransectionService;

@RestController
@RequestMapping("/transection")
public class TransectionaController {

    private final StudentService studentService;
	
	@Autowired
	TransectionService txnService;

    TransectionaController(StudentService studentService) {
        this.studentService = studentService;
    }
	
	@PostMapping("/issue")
	public String issuTxn(@RequestParam("student_id") Integer studentId,
			               @RequestParam("book_id") Integer bookId) {
		return txnService.issuedTxn(studentId, bookId);
	}
	
	@PostMapping("/return")
	public String returnTxn(@RequestParam ("student_id") Integer studentId,
			                @RequestParam("book_id") Integer bookId) {
		
		return txnService.returnTxn(studentId, bookId);
		
	}
	

}
