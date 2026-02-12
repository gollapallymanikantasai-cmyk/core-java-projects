package com.operators;

public class Asop {
	
	// assignment operator
	// = += -= *= /= %=
	
	static int a=10;
	static int b=20;
	static int result=0;
	
	

	public static void main(String[] args) {
	
		
		result+=10.5;// result=result+10.5
		System.out.println(result);//10
		
		result-=3; //result=10-3
		System.out.println(result);//7
		
		result*=20;// result=7*20
		System.out.println(result);// 140
		
		result/=10;//result=140/10
		System.out.println(result);//14
		
		result%=7;//result=14%7
		System.out.println(result);//0

	}


}
