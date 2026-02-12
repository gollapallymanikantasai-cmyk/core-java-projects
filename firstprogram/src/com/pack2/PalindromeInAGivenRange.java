package com.pack2;

import java.util.Scanner;

public class PalindromeInAGivenRange {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("start");
		int start=sc.nextInt();
		System.out.println("end");
		int end=sc.nextInt();
		while(start<=end) {
			int rev=0;
			int n=start;
			while(n>0) {
				int rem=start%10;
				rev=rev*10+rem;
				n/=10;
			}
			if(start==rev) {
				System.out.println(start);
			}
			start++;
		}

	}

}
