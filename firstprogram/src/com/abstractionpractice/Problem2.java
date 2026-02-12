package com.abstractionpractice;

abstract class Animal{
	
	Animal(){
		System.out.println("Animal sounds");
	}
	abstract void sound();
	
}

class Dog extends Animal{
	void sound() {
		System.out.println("bow bow");
	}
}

class Cat extends Animal{
	void sound() {
		System.out.println("meow meow");
	}
}

public class Problem2 {

	public static void main(String[] args) {
		
		Dog d=new Dog();
		d.sound();
		Cat c=new Cat();
		c.sound();

	}

}
