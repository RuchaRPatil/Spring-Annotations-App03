package com.cjc.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.cjc.configuration.SpringConfiguration;

public class Test {

	public static void main(String[] args) 
	{
		ApplicationContext ap = new AnnotationConfigApplicationContext(SpringConfiguration.class); 
		
	}

}
