package com.arrayspractice;

import java.util.Scanner;

public class Array5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter asize of an array: ");
		int size=sc.nextInt();
		int[] a=new int[size];
		int min=9;
		int max=0;
		System.out.println("enter numbers to know max and min: ");
		for(int i=0;i<size;i++) {
			a[i]=sc.nextInt();
			if(a[i]>max) {
				max=a[i];
			}if(a[i]<min) {
				min=a[i];
			}
		}
		System.out.println("Max= "+max+", min= "+min);

	}

}
