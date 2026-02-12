package com.practice;

public class Ops {
	
	static int a=12345;
	static int r;
	static int count=0;
	static int sum=0;
	
	public static void main(String[] args) {
		
	while(a>0) {
		r=a%10;
		count+=1;
		sum+=r;
		a/=10;
	}
	System.out.println(sum);
    System.out.println(count);
	}

}
