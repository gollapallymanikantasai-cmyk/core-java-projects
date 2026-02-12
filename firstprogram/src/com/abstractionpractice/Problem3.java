package com.abstractionpractice;

abstract class Animall {
	abstract void sound() ;

	void display() {
		System.out.println("hello");
	}

}

class Dogg extends Animall {
	void sound() {
		System.out.println("bow");
	}
}

public class Problem3 {

	public static void main(String[] args) {

		Animall d = new Dogg();
		d.sound();
		d.display();

	}

}
