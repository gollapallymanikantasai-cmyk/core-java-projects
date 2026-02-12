package com.langmethods;

public class Task1 {
	
// method inside method calling
	static void addition(int a,int b) {
		
		int c=a+b;
		
		System.out.println(c);
		subtraction(c,18);
	}
	
	static void subtraction(int i,int r) {
		
		int result=i-r;
		
		System.out.println(result);
		multiplication(result,10);
		
		
	}
	
	static void multiplication(int x,int y) {
		
		int result=x*y;
		System.out.println(result);
		division(result,20);
		
	}
	
	static void division(int a,int b) {
		int res=a/b;
		System.out.println(res);
		
	}
	
	
	public static void main(String[] args) {
		
		addition(10,20);
		

	}

}
