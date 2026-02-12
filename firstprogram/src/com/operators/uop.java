package com.operators;

public class uop {
	
	static int a=5;
	static int b=10;

	public static void main(String[] args) {
		
		System.out.println(a++);// post increment it will print 5 and next it will increment its value
		System.out.println(a); // after increment the value is 6
		
		System.out.println(++a);// pre increment it will increment first 
		
		System.out.println(b--); // post decrement : first it will print a value then it will decrease with -1
		System.out.println(b);
		System.out.println(--b);//pre decrement : first it will decrease with -1 then it will print a value

	}

}
