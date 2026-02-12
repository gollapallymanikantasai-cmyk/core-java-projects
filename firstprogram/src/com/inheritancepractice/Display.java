package com.inheritancepractice;

class Animal{
	
}
class Dog extends Animal{
	
}
class GermanShapered extends Dog{
	
}
class husky extends Dog{
	
}
class Show{
	Animal dis() {
		return new Animal();
	}
}
class Show1 extends Show {
	 Dog dis() {
		return new Dog();
	}
}

public class Display {

	public static void main(String[] args) {
		Show1 s=new Show1();
		System.out.println(s.dis());

	}

}
