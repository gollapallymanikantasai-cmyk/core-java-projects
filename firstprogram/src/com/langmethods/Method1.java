package com.langmethods;


public class Method1 {
	
	
	
	// method with no return type and no arguments
	
	// instance methods
    void instance() {
    	System.out.println("instance method called ");
    }
    
    //static methods
    static void Static() {
		Method1 m=new Method1();
		m.instance();
    	System.out.println("static method called");


    	
    }

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println();
		Method1.Static();

	}

}
