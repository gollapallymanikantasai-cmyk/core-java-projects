package com.dailytasks;

import java.util.Scanner;

public class Bitwise {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number to check odd or even: ");
		int a=sc.nextInt();
		System.out.println((a&1)==0);

	}

}
