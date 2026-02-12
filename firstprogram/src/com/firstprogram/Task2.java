package com.firstprogram;

public class Task2 {
	
	static void Vcube() {
		System.out.println("static method called");
		Task2 t= new Task2();
		t.solutions();
	}
	
	void solutions() {
		System.out.println("instance method called");
	}

	public static void main(String[] args) {
		
		Vcube();
		System.out.println("main method called");
 
	}

}
