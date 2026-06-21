package com.project.library.service;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import com.project.library.model.Book;
import com.project.library.model.Student;
import com.project.library.model.Transection;
import com.project.library.model.TransectionStatus;
import com.project.library.model.TransectionType;
import com.project.library.repository.TransectionRepo;

import jakarta.validation.ValidationException;



@RunWith(MockitoJUnitRunner.class)  // It tells which type of runner i need to writing test cases
public class TransectionServiceTest {
	
	@InjectMocks
	TransectionService transectionService;
	
	 @Mock   // create an object of studentService for transactionServiceTests class
	 StudentService studentService;

	 @Mock
	 TransectionRepo transectionRepo;
	 
	 @Mock
	 AuthorService authorService;
	 
	 @Mock
	 BookService bookService;
	

	
	@Test  // making this function act like a test case which is independently executable
	public void  testIssueTxn() {
		
		Integer bookId= 2000;
		Integer studentId=1000;
		Integer transectionId=5000;
		String externalTxnId=UUID.randomUUID().toString();
		
		// creating dummy book
		Book book= new Book();
		book.setId(bookId);
		book.setAvailable(true);
		book.setStudent(null);
		
		Student student = new Student();
		student.setId(studentId);
		
		Book updatedBook= new Book();
		updatedBook.setId(bookId);
		updatedBook.setAvailable(false);
		updatedBook.setStudent(student);
		
		Transection transection=new Transection();
		transection.setId(transectionId);
		transection.setExternalTxnId(externalTxnId);
		transection.setTxnStatus(TransectionStatus.PENDING);
		transection.setTxnType(TransectionType.ISSUE);
		transection.setBook(book);
		transection.setStudent(student);
		
		Transection updatedTransection=new Transection();
		updatedTransection.setId(transectionId);
		updatedTransection.setExternalTxnId(externalTxnId);
		updatedTransection.setTxnStatus(TransectionStatus.SUCCESS);
		updatedTransection.setTxnType(TransectionType.ISSUE);
		updatedTransection.setStudent(student);
		
		Mockito.when(bookService.findById(Mockito.eq(bookId))).thenReturn(book);
		Mockito.when(studentService.findById(Mockito.eq(studentId))).thenReturn(student);
		Mockito.when(bookService.findBookIssued(Mockito.eq(studentId))).thenReturn(new ArrayList<Book>());
			
		Mockito.when(transectionRepo.save(Mockito.any())).thenReturn(transection);
		Mockito.when(bookService.create(Mockito.any())).thenReturn(updatedBook);
		Mockito.when(transectionRepo.save(Mockito.any())).thenReturn(updatedTransection);
		
		
		
		String actualTxnId= transectionService.issuedTxn(studentId, bookId);
		
		Mockito.verify(bookService, Mockito.times(1)).findById(bookId);
		Mockito.verify(studentService, Mockito.times(1)).findById(studentId);
		Mockito.verify(transectionRepo, Mockito.times(2)).save(Mockito.any());
		
		Assert.assertEquals(externalTxnId, actualTxnId);
		
		
		
		
		
		
		
		/**
		 * If we create Object like below all the Autowired dependencies will not inject
		 * which is present in TransectionService Class
		 */
//		TransectionService transection=new TransectionService();
//		transection.issuedTxn(200, 300);
		
	}
	
	@Test(expected = ValidationException.class)
	public void  testIssueTxn_InvalidStrudent() {


		Mockito.when(bookService.findById(Mockito.eq(100))).thenReturn(null);
		transectionService.issuedTxn(5, 100);
	}
}
