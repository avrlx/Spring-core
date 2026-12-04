package com.springcore.lifeCycle;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
public class test {
	public static void main(String arg[]) {
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/lifeCycle/config.xml");
		Food temp = (Food) context.getBean("food");
		System.out.println(temp);
		// regestering shutdown hook
		context.registerShutdownHook();
	}

}
