package com.abstraction;

public class FullTimeEmployee extends Employee {
	double monthlySalary;
	FullTimeEmployee(String name,int id,double sal){
		super(name,id);	
		this.monthlySalary=sal;
	}
	
	@Override
	void calculateSalary() {
		System.out.println("monthlySalary: "+monthlySalary);
	}
	
	@Override
	void display() {
		super.display();
		calculateSalary();
	}
	
	public static void main(String[] args) {
		
		FullTimeEmployee f=new FullTimeEmployee("mani",1,20000.00);
		f.display();

	}

}
