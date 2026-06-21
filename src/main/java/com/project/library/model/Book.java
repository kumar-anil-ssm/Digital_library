package com.project.library.model;

import java.util.Date;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity
public class Book {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String name;
	
	@Enumerated(value=EnumType.STRING)
	private Genre genre;
	
	private boolean isAvailable;
	
	private Long issueCount;
	
	@CreationTimestamp
	private Date issueAt;
	
	@UpdateTimestamp
	private Date updatedAt;
	
	@JoinColumn
	@ManyToOne
	private Student student;
	
	@JoinColumn
	@ManyToOne
	private Author author;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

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

	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

	public Long getIssueCount() {
		return issueCount;
	}

	public void setIssueCount(Long issueCount) {
		this.issueCount = issueCount;
	}

	public Date getIssueAt() {
		return issueAt;
	}

	public void setIssueAt(Date issueAt) {
		this.issueAt = issueAt;
	}

	public Date getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public Author getAuthor() {
		return author;
	}

	public void setAuthor(Author author) {
		this.author = author;
	}

	public Book(Integer id, String name, Genre genre, boolean isAvailable, Long issueCount, Date issueAt,
			Date updatedAt, Student student, Author author) {
		super();
		this.id = id;
		this.name = name;
		this.genre = genre;
		this.isAvailable = isAvailable;
		this.issueCount = issueCount;
		this.issueAt = issueAt;
		this.updatedAt = updatedAt;
		this.student = student;
		this.author = author;
	}

	public Book() {
		
	}

	@Override
	public String toString() {
		return "Book [id=" + id + ", name=" + name + ", genre=" + genre + ", isAvailable=" + isAvailable
				+ ", issueCount=" + issueCount + ", issueAt=" + issueAt + ", updatedAt=" + updatedAt + ", student="
				+ student + ", author=" + author + "]";
	}
	
	
	

}
