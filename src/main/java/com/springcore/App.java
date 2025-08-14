package com.springcore;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		System.out.println("Hello");
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
		Student student = (Student) context.getBean("Student");
		System.out.println(student);
		context.registerShutdownHook();
		Address address = (Address) context.getBean("address");
		System.out.println(address);

		Calculator calculate = (Calculator) context.getBean("calculator");

	}
}
