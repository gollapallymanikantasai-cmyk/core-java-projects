package com.allproblems;

import java.util.Scanner;

public class FindPow {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int poww=n;
		int pow=sc.nextInt();
		while(pow>1) {
			poww=poww*n;
			pow--;
		}
		System.out.println(poww);
	}

}
