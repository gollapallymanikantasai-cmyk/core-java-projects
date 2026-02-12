package com.pack2;

import java.util.Scanner;

public class HappyNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		while (n > 9) {
			int sum = 0;
			while (n > 0) {
				int rem = n % 10;
				sum += rem * rem;
				n /= 10;
			}
			n = sum;
		}
		if (n == 1) {
			System.out.println("happy number");
		} else {
			System.out.println("not happy number");
		}

	}

}
