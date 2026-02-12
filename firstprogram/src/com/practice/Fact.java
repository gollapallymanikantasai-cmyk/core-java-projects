package com.practice;

import java.util.Scanner;

public class Fact {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int start =sc.nextInt();
		int end=sc.nextInt();
		for(int i=start;i<=end;i++) {
			int fact=1;
			for(int j=1;j<=i;j++) {
				fact*=j;
			}
			System.out.println(fact);
		}

	}

}
