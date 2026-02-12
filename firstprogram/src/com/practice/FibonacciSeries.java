package com.practice;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int prev=0;
		int pres=1;
		int fut=0;
		for(int i=0;i<=n;i++) {
			System.out.println(prev+" ");
			fut=prev+pres;
			prev=pres;
			pres=fut;
		}

	}

}
