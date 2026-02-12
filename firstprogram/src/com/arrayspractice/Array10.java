package com.arrayspractice;

import java.util.Scanner;

public class Array10 {

	public static void main(String[] args) {
		int a[]= {2,7,11,13};
		Scanner sc=new Scanner(System.in);
		int s=sc.nextInt();
		for(int i=0;i<a.length-1;i++) {
			if(a[i]==s) {
				System.out.println(a[i]);
				break;
			}
			for(int j=i+1;j<a.length;j++) {
				if(a[i]+a[j]==s) {
					System.out.println(a[i]+"+"+a[j]+" = "+s);
					break;
				}
			}
		}

	}

}
