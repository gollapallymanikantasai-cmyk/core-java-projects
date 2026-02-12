package com.practice;

import java.util.Scanner;

public class PalindromeOrNot {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int rev=0;
		for(int i=n;i>0;i/=10) {
			int rem=i%10;
			rev=rev*10+rem;
		}
		if(n==rev) {
			System.out.println("palindrome");
		}else {
			System.out.println("not palindrome");
		}

	}

}
