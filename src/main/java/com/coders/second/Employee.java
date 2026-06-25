package com.coders.second;

class Employee{
	private int Number;
	private String name;
	@Override
	public String toString() {
		return "Employee [Number=" + Number + ", name=" + name + ", salary=" + salary + "]";
	}
	private int salary;
	
	
	public Employee(int number, String name, int salary) {
		super();
		Number = number;
		this.name = name;
		this.salary = salary;
	}
	public int getNumber() {
		return Number;
	}
	public void setNumber(int number) {
		Number = number;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
}