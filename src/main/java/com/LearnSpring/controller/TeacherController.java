package com.LearnSpring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.LearnSpring.Entity.Teacher;
import com.LearnSpring.Service.TeacherService;

@RestController
public class TeacherController {
	
	@Autowired
	private TeacherService teacherService;
	
	@PostMapping("/Teacher")
	public String newTeacher(@RequestBody Teacher teacher) {
		teacherService.saveTeacher(teacher);
		return "Teacher Info Saved";
	}
}
