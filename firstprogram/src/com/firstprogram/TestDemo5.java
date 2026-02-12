package com.firstprogram;

public class TestDemo5 {
	byte b=(byte) -130; // (1 byte--> 8 bits-->2^7=128-1=127)explicit data object
	short s=(byte)-32769;// 2 bytes--> 16 bits--> 2^15= 32768-1=32767
	int i=2147483647;// 4 bytes--> 32 bits--> 2^31=2147483648-1=2147483647
	long l=922337205;// 8 bytes--> 64 bits-->2^63==922337203685477808
	
	float f=1.52f;
	double d=10.00;
	
	char c='a';
	boolean boo=true ;
	
	public static void main(String[] args) {
		
		TestDemo5 t=new TestDemo5();
	
		System.out.println("byte value: "+ t.b);
		System.out.println("short value: "+ t.s);
		System.out.println("int value: "+ t.i);
		System.out.println("long value: "+ t.l);
		System.out.println("float value: "+ t.f);
		System.out.println("double value: "+ t.d);
		System.out.println("char value: "+ t.c);
		System.out.println("boolean value: "+ t.boo);
		
		
		

	}

}
