package com.switchcase;
import java.math.*;

import java.util.Scanner;
//Create a menu-driven program using nested switch to perform basic arithmetic operations. 
//First, user chooses Operation Type (Arithmetic, Advanced). Then inside:
//
//Arithmetic: Add, Subtract, Multiply, Divide
//
//Advanced: Power, Square Root

public class Test03 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number: ");
		int a=sc.nextInt();
		System.out.println("enter b number: ");
		int b=sc.nextInt();
		System.out.println("enter type arithmetic or advanced: ");
		String type=sc.next();
		switch(type) {
		case "arithmetic"->{
			System.out.println("Addition : "+(a+b));
			System.out.println("subtraction: "+(a-b));
			System.out.println("multiplication: "+(a*b));
			System.out.println("division: "+(a/b));
		}
		case"advanced"->{
			System.out.println("power of a and b: "+ Math.pow(a, b));
			System.out.println("square root of a: "+Math.sqrt(a));
			System.out.println("square root of b: "+Math.sqrt(b));
		}
		}
		sc.close();
		

	}

}
