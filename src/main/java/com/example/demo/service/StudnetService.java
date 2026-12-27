package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepo;

@Service
public class StudnetService {

	private final StudentRepo repo;
	
	public StudnetService(StudentRepo repo) {
		this.repo = repo;
	}

	public Student addstudent(Student student) {
	    System.out.println("student saved !!!");
		return repo.save(student);
	}

	public List<Student> getStudent() {
		return repo.findAll();
	}

}
