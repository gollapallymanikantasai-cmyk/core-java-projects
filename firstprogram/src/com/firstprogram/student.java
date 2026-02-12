package com.firstprogram;

public class student {
	
	// instance variable
	int i=20;
    String name="sahan";
	
    // instance method
	void mani() {
		 System.out.println("manikantasai");

	}
	
	// instance block
	
	{
		System.out.println("manikanta");
	}
	
	// static method
	static void a() {
		System.out.println("hello");
	}

	public static void main(String[] args) {
		System.out.println("java");
		student s=new student();
		s.mani();
		System.out.println(s.name);
		a();
		
      
	}

}
