package com.dailytasks;

import java.util.Scanner;

public class Swapping {
	static Scanner sc =new Scanner(System.in);
	static int a=sc.nextInt();
	static int b=sc.nextInt();
	static int temp;

	public static void main(String[] args) {
//		temp=a;
//		a=b;
//		b=temp;
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println(a);
		System.out.println(b);
		
		

	}

}
