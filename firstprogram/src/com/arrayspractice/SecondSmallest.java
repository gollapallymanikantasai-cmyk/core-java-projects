package com.arrayspractice;

public class SecondSmallest {

	public static void main(String[] args) {
		int[] a= {1,2,3,4,5,6,7,8,9};
		int fs=10;
		int ss=10;
		for(int i=0;i<a.length;i++) {
			if(a[i]<fs) {
				fs=a[i];
			}
		}
		for(int i=0;i<a.length;i++) {
			if(a[i]<ss&& a[i]!=fs) {
				ss=a[i];
			}
		}
		System.out.println(ss);

	}

}
