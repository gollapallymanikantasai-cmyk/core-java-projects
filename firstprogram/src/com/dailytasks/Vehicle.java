package com.dailytasks;

public class Vehicle {
	
	String type;
	
	Vehicle(String type){
		this.type=type;
		System.out.println("one arg "+type);
	}

	public static void main(String[] args) {
	}

}

 class Car extends Vehicle{
	String brand;
	Car(String type,String brand){
		super(type);
		this.brand=brand;
		System.out.println("two arg constructor "+type+" "+brand);
	}
	public static void main(String[] args) {

	}
}
 
 class ElectricCar extends Car{
	 double capacity;
	 ElectricCar(String type ,String brand,double capacity){
		 super(type,brand);
		 this.capacity=capacity;
		 System.out.println("three arg "+type+" "+brand+" "+capacity);
	 }
	 public static void main(String[] args) {
		 ElectricCar ec=new ElectricCar("petrol","volkswagen",40);
		 ec.display();
	}
	 
	 void display() {
		 System.out.println("Type: "+type);
		 System.out.println("brand: "+brand);
		 System.out.println("capacity: "+capacity);
		 
	 }
 }
