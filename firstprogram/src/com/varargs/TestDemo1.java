package com.varargs;


public class TestDemo1 {
	
	static void addition(int...n) {
		int sum=0;
		for(int e:n) {
			sum+=e;
			
		}
		System.out.println(sum);
	}

public static void main(String[] args) {
	
	addition(1,2);
	addition(1,2,3,4,5,5);
}
}
