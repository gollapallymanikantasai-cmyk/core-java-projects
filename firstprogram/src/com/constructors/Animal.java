package com.constructors;

class Tiger extends Animal {

	Tiger() {
		super("tiger", "male", 20);
	}

	public static void main(String[] args) {
		Tiger t = new Tiger();
		t.display();

	}

	void display() {
		System.out.println("name: " + name);
		System.out.println("gender: " + gender);
		System.out.println("age: " + age);
	}
}

public class Animal {

	String name;
	String gender;
	int age;

//	Animal(){
//		name="unknown";
//		gender="unknown";
//		age=0;
//	}
	Animal(String name, String gender, int age) {
		this.name = name;
		this.gender = gender;
		this.age = age;

	}

	public static void main(String[] args) {
		System.out.println("animal method");

	}

}
