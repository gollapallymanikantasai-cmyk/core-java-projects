package com.arrayspractice;

//Replace elements at odd indexes with their squares.
public class Array36 {
	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5 };
		for (int i = 0; i < a.length; i++) {
			if (i % 2 != 0) {
				a[i] = a[i] * a[i];
			}
		}
		for (int e : a) {
			System.out.print(e + " ");
		}
	}

}
