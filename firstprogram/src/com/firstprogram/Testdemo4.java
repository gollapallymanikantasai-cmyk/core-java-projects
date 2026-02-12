package com.firstprogram;

public class Testdemo4 {
	
	int a;

	public static void main(String[] args) {

		Testdemo4 t = new Testdemo4();
		t.a=10;
		System.out.println(t.a);
		Testdemo4 t1= new Testdemo4();
		Testdemo4 t3 = new Testdemo4();
		Testdemo4 t4 = new Testdemo4();
		
		t4=t3;
		
		
		t=null;
		
		
		
		System.out.println(t);
		System.out.println(t1);
		System.out.println(t3);
		System.out.println(t4);
	}

}
