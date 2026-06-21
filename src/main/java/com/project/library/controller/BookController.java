package com.project.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.project.library.dtos.CreateBookRequest;
import com.project.library.model.Book;
import com.project.library.service.BookService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class BookController {
	
	@Autowired
	BookService bookservice;
	
	@PostMapping("/library/create/book")
	public Book saveBook(@Valid @RequestBody CreateBookRequest createBookRequest) {
		
		return bookservice.saveBook(createBookRequest);
		
	}
	

}
