package com.inheritancepractice;

abstract class Ajith{
	abstract void Aj();
}

class Shiva extends Ajith{

	
	void Aj() {
		System.out.println("Ajith ");
	}
	
}

public class Testdemo1 {

	public static void main(String[] args) {
		
		Ajith a=new Shiva();//upcasting maintaining polymorphism
		a.Aj();

	}

}
