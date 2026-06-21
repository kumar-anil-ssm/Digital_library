package com.project.library.dtos;

import com.project.library.model.Author;
import com.project.library.model.Book;
import com.project.library.model.Genre;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateBookRequest {

	@NotBlank  // it checks-> name!=null && name.length()>0
	private String name;
	
	@NotNull
	private Genre genre;

	private Boolean isAvailable;
	
	@NotNull(message = "Auther name should not be null")
	private String authorName;
	
	private String authorCountry;
	
	@NotNull
	@Email
	private String authodEmail;

	
	
	
	
	
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Genre getGenre() {
		return genre;
	}

	public void setGenre(Genre genre) {
		this.genre = genre;
	}

	public boolean isAvailable() {
		return isAvailable;
	}

	public void setAvailable(Boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

	public String getAuthorName() {
		return authorName;
	}

	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}

	public String getAuthorCountry() {
		return authorCountry;
	}

	public void setAuthorCountry(String authorCountry) {
		this.authorCountry = authorCountry;
	}

	public String getAuthodEmail() {
		return authodEmail;
	}

	public void setAuthodEmail(String authodEmail) {
		this.authodEmail = authodEmail;
	}
	
	public Book createToBook() {
		
		 Author author =new Author();
		 author.setName(this.authorName);
		 author.setEmail(this.authodEmail);
		 author.setCountry(this.authorCountry);
		 
		 Book book=new Book();
		 book.setName(this.name);
		 book.setGenre(this.genre);
		 book.setAvailable(this.isAvailable == null ? true : this.isAvailable);
		 book.setAuthor(author);
		return book;
	}
	
	

}
