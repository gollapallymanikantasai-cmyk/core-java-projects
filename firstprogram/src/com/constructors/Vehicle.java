package com.constructors;

public class Vehicle {
	String name;
	int age;
	String city;
	Vehicle(){
		this("mani",22,"hanamkonda");
		System.out.println("no arg constructor called from vehicle");
	}
	Vehicle(String name,int age,String city){
		this.name=name;
		this.age=age;
		this.city=city;
		
	}

	public static void main(String[] args) {
		System.out.println("main method");

	}

}

class Bike extends Vehicle{
	
	int a;
	
	Bike(){
		super();
		System.out.println("no arg constructor from Bike");
	}
	
	Bike(int a){
		this.a=a;
	}
	
	void display() {
		System.out.println("name: "+name);
		System.out.println("age: "+age);
		System.out.println("city: "+city);
		
	}
	public static void main(String[] args) {
		System.out.println("main method from bike");
		Bike b=new Bike();
		b.display();
	}
}