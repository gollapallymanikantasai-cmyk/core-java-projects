package com.langmethods;

public class Exam {
	
	int doubleit(int x) {
		System.out.println("doubling: "+x);
		return 2*x;
	}
	void printit(int y) {
		System.out.println("value is: "+y);
		
	}

	public static void main(String[] args) {
		
		Exam e=new Exam();
	    e.printit(e.doubleit(5));

	}

}
