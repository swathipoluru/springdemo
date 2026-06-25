package com.coders.second;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration  // simillar to xml configuration
public class EmployeeConfig {
	@Bean
	public Employee getEmp() {
		return new Employee(101,"swathi",200000);
	}
	@Bean
	public String getName() {
		return  "helloo ";
	}
	@Bean
	public int getId() {
		return 2000;
	}
	
	
}