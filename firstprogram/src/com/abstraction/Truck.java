package com.abstraction;

public class Truck extends TestVehicle {
	
	public void start() {
		System.out.println("heavy engine ignition");
	}

	public static void main(String[] args) {
		Truck t=new Truck();
		t.start();
		t.stop();

	}

}
