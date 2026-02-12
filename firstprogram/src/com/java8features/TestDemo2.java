package com.java8features;

interface TestInf2{
	int addition(int x,int y);
}

public class TestDemo2 {

	public static void main(String[] args) {
		
		TestInf2 t1=(a,b)->{
			return a+b;
		};
		System.out.println(t1.addition(1, 2));

	}

}
