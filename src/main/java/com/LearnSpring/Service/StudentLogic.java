package com.LearnSpring.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.LearnSpring.Entity.Student;
import com.LearnSpring.repository.StudentRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@Service
public class StudentLogic {
	
	@Autowired
	StudentRepository studentRepository;
	
	public Student processingData(Student student) {
		log.debug("Fetching user info...");
		return studentRepository.save(student);
	}
}
