package com.coders.first;

public class Student {
	private int id;
	private String name;
	private int age;
	private College college;

	public Student(int id, String name, int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}
	
//	
	
	public Student() {
//		super();
		System.out.println("Iam singleton");
	}
	
	public Student(int id, String name, int age, College college) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.college = college;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", age=" + age + ", college=" + college + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public College getCollege() {
		return college;
	}
	public void setCollege(College college) {
		this.college = college;
	}
}

