package com.project.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.library.model.Book;
import com.project.library.model.Student;
import com.project.library.model.Transection;
import com.project.library.model.TransectionType;

public interface TransectionRepo extends JpaRepository<Transection, Integer> {
	

	/**
	 * select t from Transaction t where t.book.id = ?1 and t.student.id = ?1 and t.transactionType = ISSUE
       and t.transactionStatus = SUCCESS order by id desc limit 1
	 * 
	 * 
	 * SELECT * FROM transection
		WHERE student = ?
  		AND book = ?
  		AND transaction_type = ?
		ORDER BY id DESC
		LIMIT 1;
	 */
	Transection findTopByStudentAndBookAndTxnTypeOrderByIdDesc(Student student, Book book, TransectionType transectionType);
}
