package com.example.spring_student_project.bean;

import jakarta.persistence.*;

@Entity
@Table(name="students") // TO AUTOGENERATE THE TABLE
public class StudentBean {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "studentid")
	private int studentId;
	@Column
	private String studentName;
	@Column
	private String email;
	@Column
	private String course;

	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	@Override
	public String toString() {
		return "StudentBean [studentId=" + studentId + ", studentName=" + studentName + ", email=" + email + ", course="
				+ course + "]";
	}
}
