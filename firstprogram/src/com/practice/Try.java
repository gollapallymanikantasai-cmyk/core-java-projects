package com.practice;

public class Try {

	public static void main(String[] args) {
		try {
			int a=10;
			int b=0;
			int c=a/b;
		}catch(ArithmeticException e){
			System.out.println("number cannot be divided by zero");
		}
		finally {
			System.out.println("code executed succesfully");
		}

	}

}
