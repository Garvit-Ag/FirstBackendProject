package com.LearnSpring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.LearnSpring.Entity.Student;
import com.LearnSpring.Service.StudentLogic;

import jakarta.validation.Valid;

@RestController
public class StudentController {
	
	StudentLogic stud;
	
	public StudentController(StudentLogic stud) {
		// TODO Auto-generated constructor stub
		this.stud=stud;
	}
	
	@PostMapping("/newStudent")
	Student studentInfo(@RequestBody @Valid Student student) {
		return stud.processingData(student);
	}
	
	
}
