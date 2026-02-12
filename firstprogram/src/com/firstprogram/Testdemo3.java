package com.firstprogram;

public class Testdemo3 {
	
	
	// we cannot call the instance method directly we have to use reference variable
	static void Method1(){
		System.out.println("static method1");
		Testdemo3 t=new Testdemo3();
		t.Method2();
		method5(); 
		
	}
	
	// we can call the instance methods inside the another      instance methods directly!!
	void Method2() {
		System.out.println("instance emthod");
		method3();
		
		
	}
	
	void method3() {
		System.out.println("static method 3");
		Method4();
	}
	
	static void Method4() {
		System.out.println("mthod4");
		
		method5();
	}
	
	static void method5() {
		System.out.println("method5");
	}

	public static void main(String[] args) {
		
		Method1();
		
		

	}

}
