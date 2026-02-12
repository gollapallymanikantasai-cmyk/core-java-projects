package com.loopspractice;

import java.util.Scanner;

public class ProductOfDigitsInNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int prod=1;
		for(int i=n;i>0;i/=10) {
			int rem=i%10;
			prod*=rem;	
		}
		System.out.println(prod);

	}

}
