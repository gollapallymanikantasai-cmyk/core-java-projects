package com.arrays;

import java.util.Scanner;

public class Array11 {

	static void leftArray(int[] a, int start, int end) {
		for (int i = 0; i < a.length; i++) {
			while (start < end) {
				int temp = a[start];
				a[start] = a[end];
				a[end] = temp;
				start++;
				end--;
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] a = { 1, 2, 3, 4, 5 };
		System.out.println("enter a number to shift left: ");
		int r = sc.nextInt();
		if (r > a.length - 1) {
			System.out.println("plzz enter the number from 1 to " + (a.length - 1));
		} else {

			leftArray(a, 0, r-1);
			leftArray(a, r, a.length - 1);
			leftArray(a, 0, a.length - 1);



			for (int e : a) {
				System.out.print(e + " ");
			}

		}
	}
}
