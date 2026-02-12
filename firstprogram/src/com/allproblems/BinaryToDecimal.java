package com.allproblems;

import java.util.Scanner;

public class BinaryToDecimal {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		int pow=0;
		for(int i=n;i>0;i/=10) {
			int rem=i%10;
			sum+=rem*(int)Math.pow(2, pow);
			pow++;
		}
		System.out.println(sum);

	}

}
