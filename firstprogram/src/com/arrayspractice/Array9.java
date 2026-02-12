package com.arrayspractice;

import java.util.Scanner;

public class Array9 {

	public static void main(String[] args) {
		int[] a= {9,8,7,6,5};
		int large=0;
		int second=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]>large) {
				second=large;
				large=a[i];
			}else if(a[i]>second && a[i]!=large){
				second=a[i];
			}
		}
		System.out.println(second);

		
		

	}

}
