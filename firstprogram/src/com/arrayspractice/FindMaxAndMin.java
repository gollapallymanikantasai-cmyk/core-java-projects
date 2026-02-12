package com.arrayspractice;

public class FindMaxAndMin {

	public static void main(String[] args) {
		int[] a= {1,2,3,4,5,6,7,89};
		int max=0;
		int min=100;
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

	}
}
