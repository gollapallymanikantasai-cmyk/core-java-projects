package com.practice;

import java.util.Scanner;

public class CheckPrimeOrNott {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		if (n == 1 || n == 0) {
			System.out.println("not prime");
		}
		boolean isPrime=false;
		for (int i = 2; i <= n; i++) {
			  isPrime = true;
			for (int j = 2; j <= i/2 ; j++) {
				if(i%j==0) {
					isPrime = false;
				}
			}
			
		}
		if(isPrime) {
			System.out.println("prime");
		}else {
			System.out.println("not a prime");
		}
		

	}

}
