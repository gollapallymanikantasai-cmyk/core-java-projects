package com.arrayspractice;

import java.util.Scanner;

public class Array16 {

	public static void main(String[] args) {
		int[] a= {1,2,3,4,5};
		
		Scanner sc=new Scanner(System.in);
		int s=sc.nextInt();

		arr(a,0,a.length-1);
		arr(a,0,s);
		arr(a,s,a.length-1);
		for(int i=0;i<a.length;i++) {
			System.out.print(a[i]+" ");
		}
	}
	
	static void arr(int[] a,int s,int e) {
		for(int i=s;i<=e;i++) {
			int temp=a[i];
			a[i]=a[e];
			a[e]=temp;
			e--;
		}
	}

}
