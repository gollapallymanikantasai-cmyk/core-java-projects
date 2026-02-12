package com.pack1;

import java.util.Scanner;

public class PrimeOrNot {
	static boolean  isPrime(int n) {
		if(n<=0||n==1) {
			return false;
		}
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				return false;
			}
		}
		return true;
	}
	
	static boolean isPrimee(int n) {
		int count=0;
		if(n<=1) {
			return false;
		}
		for(int i=2;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		if(count==1) {
			return true;
		}else {
			return false;
		}
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		if(isPrime(n)) {
			System.out.println("prime");
		}
		else {
			System.out.println("not prime");
		}

	}

}
