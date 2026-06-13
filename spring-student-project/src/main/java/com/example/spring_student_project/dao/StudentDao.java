package com.example.spring_student_project.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.spring_student_project.bean.StudentBean;

@Repository
public interface StudentDao extends JpaRepository<StudentBean, Integer>{
	
}
