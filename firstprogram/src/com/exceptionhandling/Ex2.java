package com.exceptionhandling;

public class Ex2 {
	public static void main(String[] args) {
		int[] a=new int[5];
		try {
			a[0]=1;
			a[1]=2;
			a[2]=3;
			a[3]=4;
			a[4]=5;
			System.out.println(a[4]);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
