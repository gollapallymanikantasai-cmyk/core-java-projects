package com.ibmpractice;

import java.util.Scanner;

public class Problem9 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int[] a =new int[size];
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		for(int i=0;i<a.length;i++) {
			if(a[i+1]-a[i]!=1) {
				System.out.println(a[i]+1);
				break;
			}
		}

	}

}
