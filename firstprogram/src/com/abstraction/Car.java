package com.abstraction;

public class Car extends TestVehicle{
	
	public void start() {
		System.out.println("Car start using ignition");
	}

	public static void main(String[] args) {
		
		Car c=new Car();
		c.start();
		c.stop();

	}

}
