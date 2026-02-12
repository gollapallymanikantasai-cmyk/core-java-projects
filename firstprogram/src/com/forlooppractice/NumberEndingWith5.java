package com.forlooppractice;

import java.util.Scanner;

public class NumberEndingWith5 {

	public static void main(String[] args) {
//		Print only numbers ending with digit 5 (like 5, 15, 25...)
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			if(i%10==5) {
				System.out.println(i);
			}
		}

	}

}
