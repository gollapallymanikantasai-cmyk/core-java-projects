package com.arrayspractice;

import java.util.Scanner;

public class Array7 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a size: ");
		int size=sc.nextInt();
		int[] a=new int[size];
		System.out.println("enter numbers: ");
		for(int i=0;i<size;i++) {
			a[i]=sc.nextInt();
		}
		for(int i=size-1;i>=0;i--) {
			System.out.print(a[i]+" ");
		}

	}

}
