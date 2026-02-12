package com.firstprogram;

public class Exam {
	
	static int value=5;
	
	void Mani() {
		value+=10;
	}

	public static void main(String[] args) {
		Exam e = new Exam();
		Exam b = new Exam();
		
		
		e.Mani();
		b.Mani();
		System.out.println(Exam.value);

	}

}
