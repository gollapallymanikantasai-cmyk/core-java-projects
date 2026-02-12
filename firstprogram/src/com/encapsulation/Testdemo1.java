package com.encapsulation;

class Student implements Cloneable{
	String name;
	int id;
	Address add;
	public Student(String name, int id,Address add) {
		this.name = name;
		this.id = id;
		this.add=add;
	}
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	
}

class Address{
	String city;
	String state;
	public Address(String city, String state) {
		this.city = city;
		this.state = state;
	}
	
}

public class Testdemo1{
	public static void main(String[] args) throws CloneNotSupportedException {
		Address a=new Address("hyderabad","Telangana");
		Student s=new Student("mani",1,a);
		Student s1=(Student)s.clone();
		s1.add.city="hanamkonda";
		System.out.println(s.id);
		System.out.println(s.name);
		System.out.println(s.add.city);
		System.out.println(s.add.state);
		System.out.println("**********************");
		System.out.println(s1.id);
		System.out.println(s1.name);
		System.out.println(s1.add.city);
		System.out.println(s1.add.state);
		

	}

}
