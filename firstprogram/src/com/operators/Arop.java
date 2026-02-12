package com.operators;

import java.util.Scanner;

public class Arop {
	// arithmetic operators
	//+ - * % /
	
	Scanner sc=new Scanner(System.in);
	int a=sc.nextInt();
	int b=sc.nextInt();

	public static void main(String[] args) {
		Arop ar=new Arop();
		
		System.out.println("addition of two values: "+(ar.a+ar.b));
		System.out.println("difference of two values: "+(ar.a-ar.b));
		System.out.println("multiplication of two values: "+ar.a*ar.b);
		System.out.println("quotient of two values : "+ar.b/ar.a);
		System.out.println("remainder of two values : "+(ar.b%ar.a));


	}

}
