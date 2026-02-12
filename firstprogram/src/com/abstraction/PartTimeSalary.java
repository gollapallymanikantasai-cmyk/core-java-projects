package com.abstraction;

public class PartTimeSalary extends Employee{
	
	double hourlyRate;
	int hourlyWorked;
	
	PartTimeSalary(String name,int id,double hourlyRate,int hourlyWorked){
		super(name,id);
		this.hourlyRate=hourlyRate;
		this.hourlyWorked=hourlyWorked;
	}
	
	void calculateSalary() {
		System.out.println("hourly salary: "+(hourlyRate*hourlyWorked));
	}
	
	void display() {
		super.display();
		calculateSalary();
	}

	public static void main(String[] args) {
		PartTimeSalary p=new PartTimeSalary("mani",2,50,12);
		p.display();
		

	}

}
