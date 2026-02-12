package com.operators;

public class Uop2 {
	// ++ -- 

	public static void main(String[] args) {
		
		int a=8;
		int b=7;
		
		System.out.println(a++ - b++ - --b - a-- - a++ - ++b);
		                   
		System.out.println(a);
		System.out.println(b);

	}

}
