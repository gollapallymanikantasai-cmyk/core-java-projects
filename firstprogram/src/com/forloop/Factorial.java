package com.forloop;

import java.util.Scanner;

public class Factorial {
	
	static int Findfact(int num) {
		int fact=1;
		for(int i=1;i<=num;i++) {
			fact*=i;
		}
		return fact;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number: ");
		int n=sc.nextInt();
		int factorial=Findfact(n);
		System.out.println("factorial of a given number: "+factorial);
		sc.close();
		

	}

}
