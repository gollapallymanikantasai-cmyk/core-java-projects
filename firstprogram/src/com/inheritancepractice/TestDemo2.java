package com.inheritancepractice;

//Greeting System
//
//Class Greeting → method sayHello().
//Subclass FriendlyGreeting → override sayHello().
//Also overload sayHello(String name).
//Test both using upcasting.

class Greeting{
	void sayHello() {
		System.out.println("hiiii");
	}
}
class FriendlyGreeting extends Greeting{
	@Override
	void sayHello() {
		System.out.println("hellooooo");
		System.out.println("mani loves anjana");
	}
	
	void sayHello(String name) {
		System.out.println("hiii"+name);
	}
}

public class TestDemo2 {

	public static void main(String[] args) {
		Greeting f=new FriendlyGreeting();
		f.sayHello();
		

	}

}
