package com.vcube.springbootapp01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.vcube.springbootapp01.entity.Student;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(Application.class, args);

	    Student s=context.getBean(Student.class);
	    
	    System.out.println(s.getSid());
	    System.out.println(s.getSname());
	    
	}
	

}
