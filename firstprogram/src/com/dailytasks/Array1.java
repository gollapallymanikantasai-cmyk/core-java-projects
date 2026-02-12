package com.dailytasks;

public class Array1 {

	public static void main(String[] args) {
		int[][] a = { { 1, 2, 3 }, { 5, 6, 7}, { 9, 10, 11} };
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {

				if (i % 2 == 0) {
					int start = 0;
					int end = a[i].length - 1;
					while (start < end) {
						int temp = a[i][start];
						a[i][start] = a[i][end];
						a[i][end] = temp;

						start++;
						end--;
					}

				}
				if (i % 2 != 0 && i != j) {
					a[i][j] *= 2;
				}
				if (i == j) {
					a[i][j] = a[i][j] * a[i][j];
				}

			}
		}

		for (int[] e : a) {
			for (int s : e) {
				System.out.print(s + " ");
			}
			System.out.println();
		}

	}

}
