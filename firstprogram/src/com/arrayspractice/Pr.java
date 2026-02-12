package com.arrayspractice;

public class Pr {

	public static void main(String[] args) {
		int[] a = { 1, 2, 5 };
		int missing=1;
		for (int i = 0; i < a.length-1 ; i++) {
			boolean status = false;
			if (a[i+1]-a[i]!=1) {
				System.out.println(a[i]+1);
			}
			
		}
		

	}

}
