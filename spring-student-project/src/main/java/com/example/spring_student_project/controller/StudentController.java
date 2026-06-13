package com.example.spring_student_project.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_student_project.bean.StudentBean;
import com.example.spring_student_project.dao.StudentDao;

@RestController
@RequestMapping("/student")
public class StudentController {

	private final StudentDao sdao;

	// Constructor Injection
	StudentController(StudentDao sdao) {
		this.sdao = sdao;
	}

	// 1. CREATE: Insert a new student record
	@PostMapping("/add")
	public String addStudent(@RequestBody StudentBean sb) {
		sdao.save(sb);
		return "<h1>Record Inserted Successfully</h1>";
	}

	// 2. UPDATE: Modify an existing record in the table
	@PutMapping("/update")
	public String updateStudent(@RequestBody StudentBean sb) {
		if (sdao.existsById(sb.getStudentId())) {
			sdao.save(sb);
			return "<h1>Record Updated Successfully</h1>";
		}
		return "<h1>Update Failed: Record Not Found</h1>";
	}

	// 3. DELETE: Remove a student by ID
	@DeleteMapping("/delete/{id}")
	public String deleteStudent(@PathVariable("id") int id) {
		if (sdao.existsById(id)) {
			sdao.deleteById(id);
			return "<h1>Record Deleted Successfully</h1>";
		}
		return "<h1>Record Not Found, Delete Failed</h1>";
	}

	// 4. READ: Retrieve all student table contents
	@GetMapping("/allstudents")
	public List<StudentBean> getAllStudents() {
		return sdao.findAll();
	}

	@GetMapping("/getstudentid/{id}")
	public StudentBean getStudentById(@PathVariable("id") int id) {
		Optional<StudentBean> opt = sdao.findById(id);
		if (opt.isPresent()) {
			return opt.get();
		}
		return null;
	}
}
