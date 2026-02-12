package com.arrays;

import java.util.Scanner;

public class TestDemo7 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int[] a= new int[size];
		
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		System.out.println(a[a.length-1]);

//		for(int i=a.length-1;i>0;i--) {
//			if(a[i]>a[i-1]) {
//				System.out.println(a[i]);
//			}
			
		
			
		
		for(int j=0;j<a.length-1;j++) {
			if(a[j]<a[j+1]) {
				System.out.println(a[j+1]);
			}
			
		}
 

	}

}
