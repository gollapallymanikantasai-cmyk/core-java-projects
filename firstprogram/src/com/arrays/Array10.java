package com.arrays;

import java.util.Scanner;

public class Array10 {
	
	static void arrayRev(int[] a,int start,int end) {
		for(int i=0;i<a.length;i++) {
			while(start<end) {
				int temp=a[start];
				a[start]=a[end];
				a[end]=temp;
				start++;
				end--;
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] a= {1,2,3,4,5};
		for(int e:a) {
			System.out.print(e+" ");
		}
		System.out.println();
		System.out.println("enter a number to shift right: ");
		int r=sc.nextInt();
		int start=0;
		int end=a.length-1;
		arrayRev(a,start,end);
		for(int e:a) {
			System.out.print(e+" ");
		}
		System.out.println();
		arrayRev(a,start,r-1);
		arrayRev(a,r,end);
		
		
		for(int e:a) {
			System.out.print(e+" ");
		}
		

	}

}
