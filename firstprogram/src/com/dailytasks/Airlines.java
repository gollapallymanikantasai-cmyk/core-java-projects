package com.dailytasks;

import java.util.Scanner;

public class Airlines {
	
	static int age;

	public static void main(String[] args) {
		
		double fare=5000;
		Scanner sc=new Scanner(System.in);
		System.out.println("hello welcome to airlines!!");
		System.out.println("please tell us how many days before did you boooked tickets??");
		int day=sc.nextInt();
		System.out.println("is it weekend?");
		boolean isWeekend=sc.nextBoolean();
		if(day>=30) {
			if(isWeekend) {
				fare=fare+fare*0.30;
			}
			fare=fare-fare*0.20;
			System.out.println("discount amount: "+fare);
			System.out.println("enter your age: ");
		    age=sc.nextInt();
			if (age<=12) {
				fare=fare-fare*0.10;
				System.out.println("discount  amount: "+fare);
			}else if(age>60) {
				fare=fare-fare*0.15;
				System.out.println("fare amount: "+fare);
			}
			
		}else if(day<7) {
			if(isWeekend) {
				fare=fare+fare*0.30;
			}
			fare=fare+fare*0.25;
			System.out.println("enter your age: ");
			age=sc.nextInt();
			if (age<=12) {
				fare=fare-fare*0.10;
				System.out.println("discount  amount: "+fare);
			}else if(age>60) {
				fare=fare-fare*0.15;
				System.out.println("fare amount: "+fare);
			}
			System.out.println("the total fare is : "+fare);
		}
		
		

	}

}
