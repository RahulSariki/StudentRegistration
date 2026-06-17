package com.student.config;

import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.student.entity.Student;

public class HiberanteConfig {
	private static SessionFactory sessionFactory;
	static {
		Configuration config=new Configuration();
		Properties props=new Properties();
		props.put("hibernate.connection.driver_class","com.mysql.cj.jdbc.Driver");
		props.put("hibernate.connection.url","jdbc:mysql://localhost:3306/studentdb");
		props.put("hibernate.connection.username","root");
		props.put("hibernate.connection.password","root");
		props.put("hibernate.dialect","org.hibernate.dialect.MySQL8Dialect");
		props.put("hibernate.hbm2ddl.auto","update");
		props.put("hibernate.show_sql","true");
		config.setProperties(props);
		config.addAnnotatedClass(Student.class);
		sessionFactory=config.buildSessionFactory();
	}
	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}
}
