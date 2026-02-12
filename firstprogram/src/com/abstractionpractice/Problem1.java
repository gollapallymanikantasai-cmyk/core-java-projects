package com.abstractionpractice;

abstract class Shape{
	
	abstract void area();
	void display() {
		
	}
	
}

class Circle extends Shape{
	
	int r;
	
	Circle(int r){
		this.r=r;
	}
	
	@Override
	void area() {
		System.out.println(Math.PI*r*r);
	}
	
	void display() {
		System.out.println("area of Circle:  ");
		area();
	}
}

class Rectangle extends Shape{
	
	
	int l;
	int b;
	
	Rectangle(int l,int b){
		this.l=l;
		this.b=b;
	}
	@Override
	void area() {
		System.out.println(l*b);
	}
	
	void display() {
		System.out.println("area of rectangle is : ");
		area();
	}
}

public class Problem1 {

	public static void main(String[] args) {
		
		Circle c=new Circle(5);
		c.display();
		Rectangle r=new Rectangle(2,3);
		r.display();

	}

}
