package com.dailytasks;

import java.util.Scanner;

public class Array3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your size: ");
		int size=sc.nextInt();
		int[] a=new int[size];
		System.out.println("enter your elements: ");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		int swapped=0;
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length-1;j++) {
				if(a[j+1]<a[j]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
					swapped++;
				}
			}
		}
		if(swapped>=1) {
		for(int e:a) {
			
			System.out.print(e+" ");
		}}
		else {
			System.out.println("its already sorted!!!");
		}

	}

}
