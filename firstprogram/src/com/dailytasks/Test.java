package com.dailytasks;

class A{
	A(){
		System.out.println("A constructor");
	}{
		System.out.println("A instance blockk");
	}
}

class B extends A{
	B(){
		System.out.println("B constructor");
	}{
		System.out.println("B instance Bllock");
	}
}

public class Test {

	public static void main(String[] args) {
		B b=new B();

	}

}
