package com.constructors;

public class ADC {
	
	 int a;
	 int b;
	 String c;
	 
	 public ADC(int a,int b,String c){
		 this.a=1;
		 this.b=2;
		 this.c="unknown";
	 }
	

	public static void main(String[] args) {
		ADC a=new ADC(1,2,"unknown");
		System.out.println(a.a);
		System.out.println(a.b);
		System.out.println(a.c);




	}

}
