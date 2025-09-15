package com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String[] args) {
		
		ApplicationContext container = new ClassPathXmlApplicationContext("beans.xml");
		//studentDetails(container);
		Employee employee = container.getBean("emp" , Employee.class);
		System.out.println(employee);
		System.out.println(employee.getHobbies());
		
		Student student = container.getBean("st" , Student.class);
		System.out.println(student);
		System.out.println(student.getAddress());

	
	 
	}

	private static void studentDetails(ApplicationContext container) {
		Student student = container.getBean("st" , Student.class);
		System.out.println(student);
		Student student2 = container.getBean("st2" , Student.class);
		System.out.println(student2);
	}
	

}
