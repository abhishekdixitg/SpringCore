package com.springcore.autowire.annotations;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringApplication {
	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext(
				"com/springcore/autowire/annotations/autowireAnnotationsConfig.xml");
		Employee emp = context.getBean("empl", Employee.class);
		System.out.println(emp);
	}
}
