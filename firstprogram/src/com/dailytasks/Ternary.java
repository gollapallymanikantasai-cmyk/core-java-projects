package com.dailytasks;

import java.util.Scanner;

public class Ternary {
//	Write a program to assign grades based on marks using
//	nested ternary operators: ≥ 90 → A ≥ 75 → B ≥ 50 → C else → Fail

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your marks: ");
		int m=sc.nextInt();
		String r=m>=0?(m>=90?"A":(m>=75?"B":(m>=60?"c":"FAIL"))):"FAIL";
		System.out.println(r);
	
	}

}
