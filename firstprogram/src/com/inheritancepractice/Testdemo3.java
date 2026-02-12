package com.inheritancepractice;

//4️⃣ Shape Hierarchy
//
//Class Shape with overloaded method area() for:
//
//area(int side) → square
//
//area(int l, int b) → rectangle
//
//Subclass Circle overrides area() and calculates area using radius.

class Shapee{
	void area() {
		
	}
	void area(int side) {
		System.out.println(side*side);
	}
	void area(int l,int b) {
		System.out.println(l*b);
	}
}

class Circleee extends Shapee{
	int r=5;
	void area() {
		System.out.println(3.14*r*r);
	}
}

public class Testdemo3 {

	public static void main(String[] args) {
		Circleee c=new Circleee();
		c.area();

	}

}
