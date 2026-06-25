package com.coders.first;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("person")
@Scope("prototype")

public class Person {
//	@Value("101")        field injection
	private int id;
//	@Value("ram")          
	private String name;
//	@Value("22")
	private int age;
	
//	@Autowired
	 private Location cl;
	
	
	public Person() {
		System.out.println("ok.....");
//		super();
	}
	@Autowired
	public Person(@Value("103") int id, @Value("rahul") String name,@Value("29") int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		
	}

	public int getId() {
		return id;
	}
//@Value("102")
	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}
//@Value("raj")
	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}
//@Value("25")   //setter Injection
	public void setAge(int age) {
		this.age = age;
	}
	
	
	@Override
	public String toString() {
		return "Person [id=" + id + ", name=" + name + ", age=" + age + " " + "cl=" + cl +" ]";
	}
	
}
