package com.inheritancepractice;
//Class Calculator:
//
//Methods: add(int a, int b), add(double a, double b),
//add(int a, int b, int c) (👉 overloading).
//
//Subclass ScientificCalculator:
//
//Override add(double a, double b) to print "Adding in ScientificCalculator"
//before returning the sum.

class Calculator{
	void add(int a,int b) {
		System.out.println(a+b);
	}
	void add(double a,double b){
		System.out.println(a+b);
	}
	void add(int a,int b,int c){
		System.out.println(a+b+c);
	}
}

public class ScientificCalculator extends Calculator{
	@Override
	void add(double a,double b) {
		System.out.println("Adding in ScientificCalculator");
		System.out.println(a+b);
	}

	public static void main(String[] args) {
		ScientificCalculator sc=new ScientificCalculator();
		sc.add(1.0, 2.0);

	}

}
