package com.langmethods;

import java.util.Scanner;

public class Method4 {
	
	double rectange(int l,int b) {
		return l*b;
	}
	
	double circle(int r) {
		return 3.14*r*r;
	}
	
	double triangle(int b,int h) {
		return 0.5*b*h;
	}
	
	double square(int side) {
		return side*side;
	}
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Method4 m=new Method4();
		System.out.println("enter length: ");
		int length=sc.nextInt();
		System.out.println("enter breadth: ");
		int breadth=sc.nextInt();
		System.out.println("enter base:");
		int base=sc.nextInt();
		System.out.println("enter height: ");
		int height=sc.nextInt();
		System.out.println("enter radius");
		int radius=sc.nextInt();
		System.out.println("enter side: ");
		int side=sc.nextInt();
		
		double rec=m.rectange(length, breadth);
		double tri=m.triangle(base, height);
		double circle=m.circle(radius);
		double square=m.square(side);
		
		System.out.println("area of rectangle: "+rec);
		System.out.println("area of triange: "+tri);
		System.out.println("area of circle: "+circle);
		System.out.println("area of square: "+square);
		
		
		

		

	}

}
