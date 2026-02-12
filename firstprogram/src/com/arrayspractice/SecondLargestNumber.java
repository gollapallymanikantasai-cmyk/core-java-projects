package com.arrayspractice;

public class SecondLargestNumber {

	public static void main(String[] args) {
		int[] a= {1,9,3,4,5,6,7,8};
		int fl=0;
		int sl=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]>fl) {
				fl=a[i];
			}
		}
		for(int i=0;i<a.length;i++) {
			if(a[i]>sl&&a[i]!=fl) {
				sl=a[i];
			}
		}
		System.out.println(sl);

	}

}
