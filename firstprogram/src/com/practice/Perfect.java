package com.practice;

import java.util.Scanner;

public class Perfect {

	static boolean isPerfect(int n) {
		int sum = 0;
		for (int i = 1; i < n; i++) {
			if (n % i == 0) {
				sum += i;
			}
		}
		if (sum == n) {
			return true;
		} else {
			return false;
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number to know its perfect or not");
		int n = sc.nextInt();
		boolean perfect = isPerfect(n);
		if (perfect) {
			System.out.println("it is a perfect number");
		} else {
			System.out.println("it is not a perfect number");
		}

	}

}
