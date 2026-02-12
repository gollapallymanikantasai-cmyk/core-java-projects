package com.firstprogram;

public class Testdemo2 {
	
	// instance variables
	// these instance variables are allocated the memory in heap area
	// heap area is to allocate memory for the objects in the classes
	
	// we declared the variable not initialized or assigned value to it
	int jerseyno;
	String name;
	
	// static variables
	// these static variables are allocated memory in method area
	// method area is to allocate the memory for static variables and methods
	static int countryid;
	static String countryname;
	
	// static block
	// without creating an object  we can load the static block automatically
	// jvm will execute the static block first then it will go through the main method
	static {
		System.out.println("static block");
	}

	public static void main(String[] args) {
		
		
		System.out.println(countryid);
		System.out.println(countryname);
		
		// for every instance variable or blocks we have to create an object 
		
		Testdemo2 t= new Testdemo2();
		
		System.out.println(t.jerseyno);
		System.out.println(t.name);

	}

}
