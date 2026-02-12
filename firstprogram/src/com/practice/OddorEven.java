package com.practice;

import java.util.Scanner;

public class OddorEven {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number to know odd or even: ");
		int n=sc.nextInt();
		if (n%2==0) {
			System.out.println("even");
		}else {
			System.out.println("odd");
		}

	}

}
