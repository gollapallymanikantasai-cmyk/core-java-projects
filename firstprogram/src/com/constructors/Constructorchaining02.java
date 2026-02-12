package com.constructors;

public class Constructorchaining02 {
	static String name;
	static int age;
	static double sal;
	static long mobile;
	static String city;
	
//	Constructorchaining02(){
////		this("manikantasai",22,"hanamkonda");
//		System.out.println("no arg constructor of Constructorchaining02");
//		
//		
//	}
	Constructorchaining02(String name,int age){
		this("manikantasai",22,"hyderabad");

		System.out.println("parameterized constructor");
		this.name=name;
		this.age=age;
		
	}
	Constructorchaining02(String name,int age,String city){
		this.name=name;
		this.age=age;
		this.city=city;
		
		
	}
	void display() {
		System.out.println("Name: "+name);
		System.out.println("age: "+age);
		System.out.println("mobile: "+mobile);
		System.out.println("salary: "+sal);
		System.out.println("city: "+city);
	}
	public static void main(String[] args) {
		Constructorchaining02 cc=new Constructorchaining02("sai",22);
		cc.display();
			


	}

}

class Constructorchaining01 extends Constructorchaining02{ 

	Constructorchaining01(String name,int age){
		super(name, age);
		System.out.println("no arg constructor of Constructorchaining01");
	}

	
	public static void main(String[] args) {
		Constructorchaining01 cc=new Constructorchaining01("mani",22);
		cc.display();
		
		
	}
}
