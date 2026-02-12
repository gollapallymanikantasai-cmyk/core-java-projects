package com.forlooppractice;

import java.util.Scanner;

public class PrintNumbersDivisibleBy3 {
//	Print numbers divisible by 3 between 1 and 50
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			if(i%3==0) {
				System.out.println(i);
			}
		}

	}

}
