package com.allproblems;

import java.util.Scanner;

public class Pr3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int p=1;
		for(int i=n;i>0;i/=10) {
			int rem=i%10;
			p*=rem;
		}
		System.out.println(p);

	}

}
