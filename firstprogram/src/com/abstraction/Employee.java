package com.abstraction;

public abstract class Employee {
	String name;
	int id;
	
	Employee(String name,int id){
		this.name=name;
		this.id=id;
	}
	
	abstract void calculateSalary();
	void display() {
		System.out.println("name: "+name);
		System.out.println("id: "+id);
	}
	
}
