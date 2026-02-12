package com.arrayspractice;

import java.util.Scanner;

public class Array23 {
	
	
	
	public static boolean isPrime(int n) {
		if(n==1) {
			return false;
		}else {
			for(int i=2;i<=n/2;i++) {
				if(n%i==0) {
					return false;
				}
			}
		}
		return true;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of the matrix");
		int size=sc.nextInt();
		int count=0;
		int[][] a= new int[size][size];
		for(int i=0;i<a.length;i++) {
			System.out.println("enter " +i+" row");
			for(int j=0;j<a.length;j++) {
				a[i][j]=sc.nextInt();
			}
		}
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length;j++) {
				if(isPrime(a[i][j])) {
//					System.out.print(a[i][j]+" ");
					a[i][j]=a[i][j];
					count++;
				}else {
					a[i][j]=0;
				}
			}
//			System.out.println();
		}
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println("number of prime numbers in the matrix are: "+count);

	}

}
