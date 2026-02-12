package com.arrayspractice;

import java.util.Scanner;

public class Array6 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your array size: ");
		int size=sc.nextInt();
		int[] a=new int[size];
		int pos=0;
		boolean status=false;
		System.out.println("enter numbers ");
		for(int i=0;i<size;i++) {
			a[i]=sc.nextInt();
		}
		System.out.println("enter a number to search: ");
		int n=sc.nextInt();
		for(int i=0;i<size;i++) {
			if(n==a[i]) {
				pos=i;
				status=true;
			}
		}
		if(status) {
			System.out.println("number found at "+pos+" position");
		}else {
			System.out.println("number not found");
		}
		

	}

}
