package com.project.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.library.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>  {

}
