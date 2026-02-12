package com.arrayspractice;

import java.util.Scanner;

public class Pr5 {

	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		System.out.println("enter your size: ");
//		int size=sc.nextInt();
//		int[] a=new int[size];
//		for(int i=0;i<size;i++) {
//			a[i]=sc.nextInt();
//		}
		int[] a= {1,0,0,2,3,4};
		int start = 0;
		int end = a.length - 1;
		for (int i = 0; i < a.length; i++) {
			if(a[i]==0) {
				start++;
			}
		}
		for(int i=0;i<a.length;i++) {
			if(a[i]!=0) {
				System.out.print(a[i]+" ");
			}
		}
		
		for(int i=0;i<start;i++) {
			System.out.print(0+" ");
		}
		
	}

}
