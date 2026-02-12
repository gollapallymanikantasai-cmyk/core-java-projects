package com.constructors;

import java.util.Scanner;

public class Defaultconstructors {
	
	Scanner sc=new Scanner(System.in);
	
	int a=sc.nextInt();
	int b=sc.nextInt();

	public static void main(String[] args) {
		
		Defaultconstructors dc=new Defaultconstructors();
		System.out.println(dc.a+dc.b);

	}

}
