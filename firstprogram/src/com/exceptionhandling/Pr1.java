package com.exceptionhandling;

import java.util.Scanner;

public class Pr1 {
//	Divide two numbers (handle ArithmeticException)
//
//	Input two integers. If denominator is zero, print "Cannot divide by zero".

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		try {
			System.out.println(a/b);
		}catch(ArithmeticException r){
			System.out.println("Cannot divided by zero's ");
		}finally {
			System.out.println("Thank you");
		}

	}

}
