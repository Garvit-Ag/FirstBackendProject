package com.LearnSpring.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.LearnSpring.Entity.Student;
import com.LearnSpring.Entity.Teacher;
import com.LearnSpring.repository.TeacherRepository;

@Service
public class TeacherService {
	
	@Autowired
	private TeacherRepository teacherRepository;
	
	public Teacher saveTeacher(Teacher teacher) {
	    for (Student s : teacher.getStudents()) {
	        s.setTeacher(teacher);
	    }
	    return teacherRepository.save(teacher);
	}

}
