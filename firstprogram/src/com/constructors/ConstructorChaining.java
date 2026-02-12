package com.constructors;

// constructor chaining this();
public class ConstructorChaining {
	static String name;
	static int age;
	static long mobile;
	static String city;
	static double sal;

	 ConstructorChaining() {
		
		this("mani",22);


	}
	 ConstructorChaining(String name,int age){
		 this(1200000,9885409208l,"hanamkonda");
	
		 this.name=name;
		 this.age=age;
		 
	 }
	 ConstructorChaining(double sal,long mobile,String city){
		 this.sal=sal;
		 this.mobile=mobile;
		 this.city=city;
	 }
	 ConstructorChaining(String city){
		 this.city=city;
	 }
	public static void main(String[] args) {
		
		ConstructorChaining cc=new ConstructorChaining();
        display();
	}
	
	static void display() {
		System.out.println("Name: "+name);
		System.out.println("age: "+age);
		System.out.println("mobile: "+mobile);
		System.out.println("salary: "+sal);
		System.out.println("city: "+city);
		

	}

}
