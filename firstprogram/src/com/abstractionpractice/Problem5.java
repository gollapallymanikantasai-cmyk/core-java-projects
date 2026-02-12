package com.abstractionpractice;

import java.util.Scanner;

abstract class Vehicle{
	abstract void rent();
	abstract String returnVehicle();
	
	
}

class Car extends Vehicle{
	void rent() {
		Scanner sc=new Scanner(System.in);
		int rent =2000;
		System.out.println("rent per day: "+rent);
		System.out.println("how many days do you want rent:  ");
		int days=sc.nextInt();
		System.out.println("total rent is: "+(rent*days));
	}

	

	@Override
	String returnVehicle() {
		return "this car had completed its servicee";
	}
}

class Bike extends Vehicle{
	void rent() {
		Scanner sc=new Scanner(System.in);
		int rent=1000;
		System.out.println("rent per day : "+rent);
		System.out.println("how many days do you need rent: ");
		int days=sc.nextInt();
		System.out.println("total rent is: "+(rent*days));	
	}
	
	String returnVehicle() {
		return "it has 14 litres capacity";
	}
}

class Truck extends Vehicle{
	void rent() {
		Scanner sc=new Scanner(System.in);
		int rent=2500;
		System.out.println("rent per day : "+rent);
		System.out.println("how many days do you need rent: ");
		int days=sc.nextInt();
		System.out.println("total rent is: "+(rent*days));	
	}
	
	String returnVehicle() {
		return "it has 1000kgs capacity";
	}

}
public class Problem5 {

	public static void main(String[] args) {
		
		Car c=new Car();
	    c.rent();
	    System.out.println(c.returnVehicle());
	    Bike b=new Bike();
	    b.rent();
	    System.out.println(b.returnVehicle());
	    Truck t=new Truck();
	    t.rent();
	    System.out.println(t.returnVehicle());

	}

}
