package com.arrays;

import java.util.Scanner;

public class TestDemo9 {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] a= {10,20,30,40,50,60};
		for(int i=0;i<a.length;i++) {
			if(i==0 || i==a.length-1) {
				a[i]=a[i]+a[i+1];
				
			}
			if(i%2==0) {
				a[i]=a[i]+a[i+2];
			}
			System.out.print(a[i]);
		}
		
		
	}

}
