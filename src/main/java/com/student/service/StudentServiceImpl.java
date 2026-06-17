package com.student.service;

import java.util.List;

import com.student.dao.StudentDAO;
import com.student.entity.Student;

public class StudentServiceImpl implements StudentService {
	
	private StudentDAO studentDAO;
	public StudentServiceImpl(StudentDAO studentDAO) {
		this.studentDAO=studentDAO;
	}
	@Override
	public void saveStudent(Student student) {
		studentDAO.saveStudent(student);
		
	}

	@Override
	public List<Student> getAllStudents() {
		return studentDAO.getAllStudents();
	}

}
