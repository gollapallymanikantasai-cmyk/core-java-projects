package com.practice;

import java.util.Scanner;

public class Age {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your age: ");
		int age=sc.nextInt();
		if(age>=0 && age<=5) {
			System.out.println("hi baby");
		}else if(age>5 && age<=12) {
			System.out.println("hello child");
		}else if(age>12 && age<=19) {
			System.out.println("hello teen");
		}else if(age>19 && age<=35) {
			System.out.println("hello youngster");
		}else if(age>35 && age <=60) {
			System.out.println("uncle");
		}else if (age>60 && age<=120) {
			System.out.println("senior citizen");
		}
		else {
			System.out.println("invalid age");
		}

	}

}
