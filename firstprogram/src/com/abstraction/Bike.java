package com.abstraction;

public class Bike extends TestVehicle{
	
	public void start() {
		System.out.println("self start or kick");
	}

	public static void main(String[] args) {
		Bike b=new Bike();
		b.start();
		b.stop();

	}

}
