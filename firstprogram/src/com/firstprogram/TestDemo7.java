package com.firstprogram;
import java.math.*;

// user-defined class
class Vcube{
	int stdno=10;;
	int b=stdno;
	String name;
}


public class TestDemo7 {
	
	// normal object data types
	String s="manikantasai";
	BigInteger b=new BigInteger("1234");
	BigInteger b1=new BigInteger("1234");
	BigDecimal bi=new BigDecimal('A');
	BigDecimal bi1=new BigDecimal("1234555555555555555555555555555555555555555555555555555555555555");
	
	public static void main(String[] args) {
		
		TestDemo7 t=new TestDemo7();
		Vcube v=new Vcube();
		v.stdno=11;
		v.name="mani";
		System.out.println(t.b.add(t.b1));// addition
		System.out.println(t.b.subtract(t.b1));
		System.out.println(t.b.multiply(t.b1));
		System.out.println(t.b.divide(t.b1));
		System.out.println(t.bi.add(t.bi1));

		
		
		

	}

}
