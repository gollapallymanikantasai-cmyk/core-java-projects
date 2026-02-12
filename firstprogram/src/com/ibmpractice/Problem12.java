package com.ibmpractice;

import java.util.Scanner;

public class Problem12 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] a = { 2, -3, -4, 5, -6, 1, 5, -1 };
		int max = Integer.MIN_VALUE;
		for (int i = 0; i < a.length; i++) {
			int sum = 0;
			for (int j = i; j < a.length; j++) {
				sum += a[j];
			}
			if (sum > max) {
				max = sum;
			}
		}
		System.out.println(max);
	}
}
