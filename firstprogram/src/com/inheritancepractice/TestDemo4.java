package com.inheritancepractice;
//Class Employee → calculateSalary()
//Subclass Manager → overrides calculateSalary()
//Overload calculateSalary(double bonus)
//
//Create multiple employee types and demonstrate runtime and compile-time polymorphism.
class Employeee{
	int sal=2000;
	void calculateSalary() {
		System.out.println(sal);
	}
}

class Managerss extends Employeee{
	

	void calculateSalary() {
		System.out.println(sal+3000);
	}
	
	void calculateSalary(double bonus) {
		sal=sal+(int)bonus;
		System.out.println(sal);
	}
}
public class TestDemo4 {

	public static void main(String[] args) {
		Managerss m=new Managerss();
		m.calculateSalary();
		m.calculateSalary(200);
	}

}
