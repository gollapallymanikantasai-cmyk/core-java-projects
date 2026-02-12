package com.arrayspractice;

public class Array11 {

	public static void main(String[] args) {
		int[] a= {10,2,5,8};
		int largest=0;
		int secondlarge=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]>largest) {
				secondlarge=largest;
				largest=a[i];
			}else if(a[i]>secondlarge && a[i]!=largest) {
				secondlarge=a[i];
			}
		}
		System.out.println(secondlarge);

	}

}
