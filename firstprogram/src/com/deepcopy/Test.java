package com.deepcopy;

class Employee implements Cloneable{
	int id;
	String name;
	Address add;
	public Employee(int id, String name, Address add) {
		this.id = id;
		this.name = name;
		this.add = add;
	}
	Employee(Employee emp){
		this.id=emp.id;
		this.name=emp.name;
		this.add=new Address(emp.add.city);
	}
	
	
	void meth() {
		System.out.println(id);
		System.out.println(name);
		System.out.println(add.city);
	}
	
}

class Address{
	String city;

	public Address(String city) {
		this.city = city;
	}
	
}

public class Test {

	public static void main(String[] args) {
		Address a=new Address("HANAMKONDA");
		Employee e=new Employee(1,"MANI",a);
		Employee e1=new Employee(e);
		e1.meth();
		e.meth();
		e.add.city="warangal";
		e1.meth();
		e.meth();

	}

}
