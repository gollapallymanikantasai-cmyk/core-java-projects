package com.langmethods;

import java.util.Scanner;

public class Method3 {
	Scanner sc=new Scanner(System.in);
	
	double Addition() {
		System.out.println("enter a: ");
		int a =sc.nextInt();
		System.out.println("enter b: ");
		int b=sc.nextInt();
		return a+b;
		
	}
	
	float subtraction() {
		System.out.println("enter a: ");
		int a=sc.nextInt();
		System.out.println("enter b: ");

		float b=sc.nextFloat();
		return a-b;
	}

	public static void main(String[] args) {
		
		Method3 m=new Method3();
		double add=m.Addition();
		double sub=m.subtraction();
		System.out.println(add*sub);

	}

}
