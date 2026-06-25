package com.coders.second;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		    ApplicationContext context = new AnnotationConfigApplicationContext(EmployeeConfig.class);
		    
		    Employee emp=(Employee)context.getBean("getEmp");
		    System.out.println(emp);
		    
		    String str=(String)context.getBean("getName");
		    System.out.println(str);
		    
		    int ger=(int)context.getBean("getId");
		    System.out.println(ger);
	}
}