package com.firstprogram;

public class Task5 {
	
	static int principal=10000;
	static int rate=5;
	static int time=3;
	static int A;
	static int CI=A-principal;

	public static void main(String[] args) {
		
		A=principal*(1+rate/100)^time;
		System.out.println(A);
		System.out.println(CI);

	}

}
