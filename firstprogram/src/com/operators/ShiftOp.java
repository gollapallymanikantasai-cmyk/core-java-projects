package com.operators;

public class ShiftOp {
	// shift operators
	// left shift <<
	//right shift >> , >>>

	public static void main(String[] args) {
		int a=115;
		int b=2;
		
		int c=325;
		int d=3;
		System.out.println(a<<b);//460
		System.out.println(a>>b);//28
		
		System.out.println(a<<b);//460
		System.out.println(a>>>b);//28
		
		System.out.println(c<<d);
		System.out.println(c>>d);
		System.out.println(c>>>d);
		
		

	}

}
