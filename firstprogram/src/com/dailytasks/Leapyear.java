package com.dailytasks;

import java.util.Scanner;

public class Leapyear {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter year to know its a leap year or not: ");

		int y=sc.nextInt();
		if (y%4==0 || y%400==0) {
			System.out.println("its a leap year");
		}
		else{
			System.out.println("its not a leap year");
		}

	}

}
