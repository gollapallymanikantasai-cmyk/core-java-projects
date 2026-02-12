package com.exceptionhandling;

import java.util.Scanner;

public class Ex3 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int a =sc.nextInt();
		int b=sc.nextInt();
		try {
			System.out.println(a/b);
		}catch(Exception e) {
			System.err.println(e.getMessage());
		}
		finally {
			System.out.println("final");
		}

	}

}
