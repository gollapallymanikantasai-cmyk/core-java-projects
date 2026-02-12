package com.practice;

public class Super {
	
	String name;
	int age;
	double sal;
	String job;
	
	Super(){
		this("mani");
	}
	
	Super(String name){
		this(22);
		this.name=name;
		
	}
	Super(int age){
		this(1000000.00);
		this.age=age;
	}

	Super(double sal){
		this.sal=sal;
	}
	public static void main(String[] args) {
		Super s=new Super();

	}
	


}

class This extends Super{
	
	This(){
		super();
	}
	public static void main(String[] args) {
		This t=new This();
		t.show();
	}
	void show() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(sal);
	}
}
