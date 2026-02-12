package com.practice;

import java.util.Scanner;

public class Voting {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter age: ");
		int age = sc.nextInt();
		if (age < 18) {
			System.out.println("not eligible to vote");
			
		}else if(age<60) {
			System.out.println("eligible(adult)");
		}else {
			System.out.println("eligible(senior)");
		}

	}

}
