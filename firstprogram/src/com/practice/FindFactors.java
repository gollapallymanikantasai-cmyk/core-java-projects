package com.practice;

import java.util.Scanner;

public class FindFactors {
	
	static void Factors(int num) {
		for(int i=1;i<=num;i++) {
			if(num%i==0) {
				System.out.print(" "+ i);
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number to know its factors");
		int n=sc.nextInt();
		Factors(n);
		sc.close();
		

	}

}
