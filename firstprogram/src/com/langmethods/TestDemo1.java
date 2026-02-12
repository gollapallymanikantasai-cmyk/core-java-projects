package com.langmethods;

public class TestDemo1 {
	
	void addition(double a,int b) {
		System.out.println(a+b);
	}
	
	void subtraction(double a,int b) {
		System.out.println(a-b);
	}
	
	void multiplication(int a,int b) {
		System.out.println(a*b);
	}
	
	void division(int a ,int b) {
		System.out.println(a/b);
	}
	
	void getName(String name,String address,String college,long phone) {
		
		System.out.println(name);
		System.out.println(address);
		System.out.println(college);
		System.out.println(phone);
		
	}

	public static void main(String[] args) {
		
		TestDemo1 t=new TestDemo1();
		t.addition(128,12);
		t.subtraction(100,200);
		t.multiplication(100,12);
		t.division(200,12);
		t.getName("Manikantasai","4-1-164,kothurjenda,Hanamkonda,warangal,506001","bharath institute of higher eductaion and research",9885409208l);

	}

}
