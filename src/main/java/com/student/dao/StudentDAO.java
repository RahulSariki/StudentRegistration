package com.student.dao;

import java.util.List;

import com.student.entity.Student;

public interface StudentDAO {
	void saveStudent(Student student);
	List<Student>getAllStudents();
}
