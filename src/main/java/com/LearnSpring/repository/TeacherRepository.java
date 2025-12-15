package com.LearnSpring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import com.LearnSpring.Entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Integer>{

}
