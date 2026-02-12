package com.arrayspractice;

public class Array35 {
//	Find the difference between max and min element.
	public static void main(String[] args) {
		int[] a= {1,2,3,4,5};
		int max=0;
		int min=9;
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];
			}
			if(a[i]<min) {
				min=a[i];
			}
		}
		System.out.println(max);
		System.out.println(min);
		System.out.println(max-min);

	}

}
