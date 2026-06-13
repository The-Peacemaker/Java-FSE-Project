package com.example.spring_student_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.spring_student_project.bean.StudentBean;
import com.example.spring_student_project.dao.StudentDao;

@Controller
@RequestMapping("/mystudent")
public class MyStudentController {

	@Autowired
	private StudentDao sdao;

	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("students", sdao.findAll());
		return "index";
	}

	@GetMapping("/add")
	public String addStudent(Model model) {
		model.addAttribute("student", new StudentBean());
		return "add-student";
	}

	@PostMapping("/save")
	public String saveStudent(@ModelAttribute StudentBean student) {
		sdao.save(student);
		return "redirect:/mystudent/";
	}

	@GetMapping("/edit/{id}")
	public String editStudent(@PathVariable("id") int id, Model model) {
		java.util.Optional<StudentBean> student = sdao.findById(id);
		if (student.isPresent()) {
			model.addAttribute("student", student.get());
			return "add-student";
		}
		return "redirect:/mystudent/";
	}

	@GetMapping("/delete/{id}")
	public String deleteStudent(@PathVariable("id") int id) {
		sdao.deleteById(id);
		return "redirect:/mystudent/";
	}
}
