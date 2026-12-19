package com.rays.lifecycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestMyBean {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("myBean.xml");

		context.getBean("myBean", MyBean.class);

		((ClassPathXmlApplicationContext) context).close();

	}

}
