package com.example.demo.controller;
import com.example.demo.service.StudnetService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Student;


@RestController
@RequestMapping("/students")
public class Conroller {

	private final StudnetService service;
	//private Student s = new Student();

	public Conroller(StudnetService service) {
		this.service = service;
	}
	
	@PostMapping()
	public Student addstudent(@RequestBody Student student) {
		
		return service.addstudent(student);
	}
	
	@GetMapping
	public List<Student> getStudent() {
		return service.getStudent();
	}
	
}
