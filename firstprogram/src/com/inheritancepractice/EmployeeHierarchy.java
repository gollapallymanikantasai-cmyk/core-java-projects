package com.inheritancepractice;

class Employee{
	String name;
	int id;
	double salary;
	
	Employee(String name,int id,double salary){
		this.name=name;
		this.id=id;
		this.salary=salary;
	}
	void calculateSalary() {
		System.out.println(name);
		System.out.println(id);
		System.out.println(salary);
	}
}

class Manager extends Employee{
	double bonus;
	Manager(String name,int id,double salary,double bonus){
		super(name,id,salary);
		this.bonus=bonus;
	}
	@Override
	void calculateSalary() {
		super.calculateSalary();
		System.out.println(salary+bonus);
	}
}

class Developer extends Manager{
	String programmingLanguage;
	
	Developer(String name,int id,double salary,double bonus, String programmingLanguage){
		super(name,id,salary,bonus);
		this.programmingLanguage=programmingLanguage;
	}
	void calculateSalary() {
		super.calculateSalary();
		System.out.println(programmingLanguage);
	}
}
public class EmployeeHierarchy {

	public static void main(String[] args) {
		
		Developer d=new Developer("mani",1,120000,1000,"java");
		d.calculateSalary();
		System.out.println("*********************");
		Manager m=new Manager("ajith",2,1100000,2000);
		m.calculateSalary();
		System.out.println("*************************");
		Employee e=new Employee("krishna",3,2000000);
		e.calculateSalary();
		

	}

}
