package com.arrayspractice;

public class Problem1 {

	public static void main(String[] args) {
		int[] a= {1,2,3,4,5};
		int max=0;
		for(int e: a) {
			if(e>max) {
				max=e;
			}
		}
		System.out.println(max);

	}

}
