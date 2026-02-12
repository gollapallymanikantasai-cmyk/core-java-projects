package com.operators;

class Animal{
	
}
class Rabbit extends Animal{
	public static void main(String[] args) {
		
	}
}
public class Instanceof {

	// instance of operator
	//to check object references we can use instance of
	public static void main(String[] args) {
		
		Integer a=10;
		System.out.println(a instanceof Integer);
		System.out.println(a instanceof Number);
		System.out.println(a instanceof Object);
//		System.out.println(a instanceof String);// error : we cannot compare int to string
		System.out.println("****************************");
		System.out.println(null instanceof Integer);
		System.out.println(null instanceof String);
		System.out.println("****************************");
		
		Rabbit r=new Rabbit();
		System.out.println(r instanceof Animal);
		System.out.println(r instanceof Object);
		
	}

}
