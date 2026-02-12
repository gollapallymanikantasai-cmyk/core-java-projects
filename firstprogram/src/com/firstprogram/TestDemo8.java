package com.firstprogram;

public class TestDemo8 {
	
	// implicit type casting
	
	int i=10;
	double d=i;
	
	//auto-boxing 
	
	int a=10;
	Integer b=a;
	
	//auto-unboxing
	
	Integer x=20;
    int y=x;
	public static void main(String[] args) {
		
		TestDemo8 t=new TestDemo8();
		System.out.println(t.d);// converted to double
		System.out.println(t.b);// converted to Wrapper object data type
		System.out.println(t.y);//converted to primitive data type
		
		

	}

}
