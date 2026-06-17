package com.student.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.student.config.HiberanteConfig;
import com.student.entity.Student;

public class StudentDAOImpl implements StudentDAO {

	@Override
	public void saveStudent(Student student) {
		Session session=HiberanteConfig.getSessionFactory().openSession();
		Transaction tx=session.beginTransaction();
		session.save(student);
		tx.commit();
		session.close();
	}

	@Override
	public List<Student> getAllStudents() {
		Session session=HiberanteConfig.getSessionFactory().openSession();
		List<Student> list=session.createQuery("from Student").list();
		return list;
	}

}
