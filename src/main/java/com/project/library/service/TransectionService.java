package com.project.library.service;

import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.project.library.model.Book;
import com.project.library.model.Student;
import com.project.library.model.Transection;
import com.project.library.model.TransectionStatus;
import com.project.library.model.TransectionType;
import com.project.library.repository.BookRepository;
import com.project.library.repository.TransectionRepo;

import jakarta.validation.ValidationException;

@Service
public class TransectionService {

	@Autowired
     BookRepository bookRepository;
	@Autowired
     AuthorService authorService;
	
	@Value("${books.issued.max-allowed}")
	Integer maxAllowedBook;
	
	@Value("${book.issued.max-duration}")
	Integer maxDuration;
	
	@Value("${book.fine.perDay}")
	Integer finePerDay;
	
	@Autowired
	BookService bookService;
	
	@Autowired
	StudentService studentService;
	
	@Autowired
	TransectionRepo txnRepo;

//    TransectionService(AuthorService authorService, BookRepository bookRepository) {
//        this.authorService = authorService;
//        this.bookRepository = bookRepository;
//    }
	
	@SuppressWarnings("unused")
	public String issuedTxn(Integer studentId, Integer bookId) {
		
		/**
		 * Book id should be valid and is available 
		 * Student id should be valid no of book which is less than maximum allowed
		 */

		Book book= bookService.findById(bookId);
		//System.out.println("Inside transecrionService FindById for book Contains: "+book.toString());
		// Note: is_available column and field in java class can be skipped. we can always figure out whether a book is available or not by checking the student_id column
//		if(book!=null && book.isAvailable()) {
//			
//		}
		if(book==null && book.getStudent()!=null) {
			throw new ValidationException("Book is not available to issue");
			
		}
		
		Long originalIssueCount = book.getIssueCount() == null ? 0 : book.getIssueCount();
		
		Student student= studentService.findById(studentId);
		//System.out.println("Inside transecrionService FindById for Student Contains: "+student);
		
		if(student==null) {
			throw new ValidationException("Student id is invalid");
		}
		
		List<Book> bookList = this.bookService.findBookIssued(studentId);
		
		if(bookList==null && bookList.size() >=maxAllowedBook) {
			throw new ValidationException("Student has issued more book than max allowed");
		}
		
		Transection transection= new Transection();
		transection.setTxnStatus(TransectionStatus.PENDING);
		transection.setTxnType(TransectionType.ISSUE);
		transection.setExternalTxnId(UUID.randomUUID().toString());
		transection.setBook(book);
		transection.setStudent(student);
		
		transection= txnRepo.save(transection);
		
		try {
			book.setAvailable(false);
			book.setStudent(student);
			this.bookService.create(book);
			transection.setTxnStatus(TransectionStatus.SUCCESS);
			
		} catch (Exception e) {
			book.setAvailable(true);
			book.setStudent(null);
			this.bookService.create(book);
			transection.setTxnStatus(TransectionStatus.FAILD);
		}finally {
			this.txnRepo.save(transection);
		}
		
		
		
		return transection.getExternalTxnId();
	}

	public String returnTxn(Integer studentId, Integer bookId) {
		
		// book.studentId != null => this check only check whether the book is assigned to any student because for returnTxn book should be assigned to someone
		// book.studentId==studentId  => this check book is assigned to student with id=studentId
		
		Book book= bookService.findById(bookId);
		System.out.println("in returnTxn method: "+ "Book="+book.toString()+"StudentId in DB= "+book.getStudent());
		if(book == null || book.getStudent()==null|| book.getStudent().getId() !=studentId ) {
			 throw new ValidationException("Book is not issued to any Student");
		}
		
		Student student=studentService.findById(studentId);
		
		Transection transection= new Transection();
		transection.setTxnType(TransectionType.RETURN);
		transection.setTxnStatus(TransectionStatus.PENDING);
		transection.setBook(book);
		transection.setStudent(student);
		transection.setExternalTxnId(UUID.randomUUID().toString());
		transection.setFine(this.calculateFine(student, book));
		transection=txnRepo.save(transection);
		
		try {
			transection.setTxnStatus(TransectionStatus.SUCCESS);
			book.setAvailable(true);
			book.setStudent(null);
			bookService.create(book);  // update book with availability as true and student as null since book object has an id so it will be merged not persisted
			
		} catch (Exception e) {
			transection.setTxnStatus(TransectionStatus.FAILD);
			book.setAvailable(false);
			book.setStudent(student);
			bookService.create(book);
			
		}finally {
			txnRepo.save(transection);
		}
		
		return transection.getExternalTxnId();
	}

	public Long calculateFine(Student student, Book book) {
		
		Transection transection = txnRepo.findTopByStudentAndBookAndTxnTypeOrderByIdDesc(student, book, TransectionType.ISSUE);
		
		long daysPassed = ChronoUnit.DAYS.between(transection.getCreatedAt().toInstant(), new Date().toInstant());
		
		if((daysPassed-maxDuration)<=0) {
			return 0L;
		}
		
		return (daysPassed-maxDuration)*finePerDay;
		
	}

}
