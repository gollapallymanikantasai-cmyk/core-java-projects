package com.practice;

import java.util.Scanner;

public class MaxNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int max=0;
		for(int i=n;i>0;i/=10) {
			int rem=i%10;
			if(max<rem) {
				max=rem;
			}
		}
		System.out.println(max);

	}

}
