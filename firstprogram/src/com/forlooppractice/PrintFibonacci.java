package com.forlooppractice;

import java.util.Scanner;

public class PrintFibonacci {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int prev=0;
		int pres=1;
		int fut=0;
		for(int i=1;i<=n;i++) {
			System.out.print(prev+" ");
			fut=prev+pres;
			prev=pres;
			pres=fut; 
		}

	}

}
