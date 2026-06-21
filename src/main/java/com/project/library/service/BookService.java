package com.project.library.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.library.dtos.CreateBookRequest;
import com.project.library.model.Author;
import com.project.library.model.Book;
import com.project.library.repository.BookRepository;

@Service
public class BookService {

	@Autowired
	BookRepository bookRepo;
	
	@Autowired
	AuthorService authorService;
	
	public Book saveBook(CreateBookRequest createBookRequest) {
		Book book= createBookRequest.createToBook();
		Author author=book.getAuthor(); // till this point we have only author email name country
		
		author= this.authorService.getOrCreate(author);
		
		book.setAuthor(author);
		
		return this.bookRepo.save(book);
		
		
	}
	
	 public Book create(Book book){
	        Author author = book.getAuthor();    // Till this point we have only email address, country and name for author

	        if(author != null && author.getId() == null) {
	            author = this.authorService.getOrCreate(author);  // unique key constraint failed
	            book.setAuthor(author);
	        }

	        return this.bookRepo.save(book);
	    }

	public Book findById(Integer bookId) {
		return bookRepo.findById(bookId).orElse(null);
	}
	
	public List<Book> findBookIssued(Integer studentId){
		return this.bookRepo.findByStudentId(studentId);
	}
}
