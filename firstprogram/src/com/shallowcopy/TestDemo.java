package com.shallowcopy;

class Employee implements Cloneable{
	int id;
	String name;
	Address add;
	public Employee(int id, String name, Address add) {
		this.id = id;
		this.name = name;
		this.add = add;
	}
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	
	
}
class Address{
	String city;

	public Address(String city) {
		super();
		this.city = city;
	}
	
}

public class TestDemo {

	public static void main(String[] args) throws CloneNotSupportedException {
		Address a=new Address("hanamkonda");
		Employee e=new Employee(1,"mani",a);
		Employee e1=(Employee)e.clone();
		System.out.println(e.id);
		System.out.println(e.add.city);
		System.out.println(e1.add.city);
		e.add.city="hyd";
		System.out.println(e.add.city);
		System.out.println(e1.add.city);
		

	}

}
