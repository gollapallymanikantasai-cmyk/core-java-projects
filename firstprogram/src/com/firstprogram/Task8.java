package com.firstprogram;
import java.math.*;

public class Task8 {
	
	float f=0x2F3; //implicit type casting
	float f1=0x7B2;
	float f2=0xABC;
	float f3=0x1A3F;
	float f4=0xFace;
	float f5=0xC0FFEE;
	float f6=0xDEAD;
	

	public static void main(String[] args) {
		
		Task8 t=new Task8();
		
		System.out.println("hexadecimal to decimalllll");
		System.out.println(t.f);
		System.out.println(t.f1);

		System.out.println(t.f2);
		BigDecimal bd=new BigDecimal(t.f5);

		System.out.println(t.f3);
		System.out.println(t.f4);
		System.out.println(t.f5);
		System.out.println(t.f6);
		System.out.println(bd);




	}

}
