package com.allproblems;

import java.util.Scanner;

public class HarshadNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		int div=0;
		for(int i=n;i>0;i/=10) {
			int rem=i%10;
			sum+=rem;
		}
		div=n%sum;
		if(div==0) {
			System.out.println("harshad Number");
		}else {
			System.out.println("not a harshad number");
		}
				

	}

}
