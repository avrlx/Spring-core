package com.springcore.lifeCycle;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
public class Test {
	public static void main(String arg[]) {
//		AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/lifeCycle/config.xml");
////		Food temp = (Food) context.getBean("food");
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/lifeCycle/config.xml");
//
////		System.out.println(temp);
////		Drink temp = (Drink) context.getBean("drink");
		Sweet temp = (Sweet) context.getBean("sweet");
		System.out.println(temp);
		
//		// regestering shutdown hook
		context.registerShutdownHook();
	}

}
