package com.arrayspractice;

public class Problem2 {

	public static void main(String[] args) {
		int[] a= {1,2,3,4,5};
		int min=9;
		for(int e:a) {
			if(e<min) {
				min=e;
			}
		}
		System.out.println(min);

	}

}
