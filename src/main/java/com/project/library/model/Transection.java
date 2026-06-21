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
public class Transection {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String externalTxnId;
	
	@Enumerated(value = EnumType.STRING)
	private TransectionStatus txnStatus;
	
	@Enumerated(value=EnumType.STRING)
	private TransectionType txnType;
	
	@CreationTimestamp
	private Date createdAt;
	
	@UpdateTimestamp
	private Date updatedAt;
	
	private Long fine;
	
	@JoinColumn
	@ManyToOne
	private Student student;
	
	@JoinColumn
	@ManyToOne
	private Book book;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getExternalTxnId() {
		return externalTxnId;
	}

	public void setExternalTxnId(String externalTxnId) {
		this.externalTxnId = externalTxnId;
	}

	public TransectionStatus getTxnStatus() {
		return txnStatus;
	}

	public void setTxnStatus(TransectionStatus txnStatus) {
		this.txnStatus = txnStatus;
	}

	public TransectionType getTxnType() {
		return txnType;
	}

	public void setTxnType(TransectionType txnType) {
		this.txnType = txnType;
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public Date getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}

	public Long getFine() {
		return fine;
	}

	public void setFine(Long fine) {
		this.fine = fine;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public Book getBook() {
		return book;
	}

	public void setBook(Book book) {
		this.book = book;
	}

	
	
	
}
