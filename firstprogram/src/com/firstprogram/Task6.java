package com.firstprogram;


public class Task6 {
	
	static int a=123456789;
	static int count=0;
	static int sum=0;
	static int m;

	

	public static void main(String[] args) {

		while(a>0) {
			m=a%10;
			sum=sum+m;//5
			count+=1;//1
			a=a/10;
		}
		System.out.println(sum);
		System.out.println(count);
		
		
		
		
	
		
	}

}
