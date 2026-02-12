package com.dailytasks;

public class Ritate {

	static void rot(int[] a, int start, int end) {
		for (int i = start; i < end; i++) {
			int temp = a[i];
			a[i] = a[end - 1];
			a[end - 1] = temp;
			end--;
		}
	}

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5, 6,7,8,9,10};
		int l = a.length / 2;

		rot(a, 0, l);
		rot(a, l+1, a.length);

		for (int e : a) {
			System.out.print(e + " ");
		}
		
	}
}
