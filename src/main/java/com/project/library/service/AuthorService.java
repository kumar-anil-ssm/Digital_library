package com.project.library.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.library.model.Author;
import com.project.library.repository.AuthorRepository;

@Service
public class AuthorService {
	
	@Autowired
	AuthorRepository authorRepo;
	
	public Author getOrCreate(Author author) {
		Author authorFromDB= authorRepo.findByEmail(author.getEmail());
		if(authorFromDB==null) {
			return this.authorRepo.save(author);
		}
		
		return authorFromDB;
	}

}
