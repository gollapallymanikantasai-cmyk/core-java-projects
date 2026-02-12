package com.ibmpractice;

import java.util.Scanner;

public class Problem5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		while(n>9) {
			int sum=0;
			for(int i=n;i>0;i/=10) {
				sum+=i%10;
			}
			n=sum;
		}
		System.out.println(n);
	}

}
