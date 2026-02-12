package com.allproblems;

import java.util.Scanner;

public class Pr2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		for(int i=n;n>0;n/=10) {
			int rem=n%10;
			sum+=rem;
		}
		System.out.println(sum);

	}

}
