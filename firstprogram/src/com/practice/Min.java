package com.practice;

import java.util.Scanner;

public class Min {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int min=9;
		for(int i=n;i>0;i/=10) {
			int rem=i%10;
			if(rem<min) {
				min=rem;
			}
		}
		System.out.println(min);
	}

}
