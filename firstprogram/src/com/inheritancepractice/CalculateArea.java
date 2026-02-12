package com.inheritancepractice;


class Shape{
	void Area() {
		
	}
}
class Circle extends Shape{
	void Area() {
		int r=2;
		System.out.println(3.14*r*r);
	}
}
class Rectangle extends Shape{
	int l=3;
	int b=4;
	void Area() {
		System.out.println(l*b);
	}
}
class Triangle extends Shape{
	int b=3;
	int h=4;
	void Area() {
		System.out.println(0.5*b*h);
	}
}
public class CalculateArea {

	public static void main(String[] args) {
		
		Circle c=new Circle();
		c.Area();
		System.out.println("*******************");
		Rectangle r=new Rectangle();
		r.Area();
		System.out.println("*********************");
		Triangle t=new Triangle();
		t.Area();
		

	}

}
