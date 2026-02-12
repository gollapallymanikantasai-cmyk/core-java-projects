package com.arrays;

import java.util.Scanner;

public class TestDemo4 {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int fact=1;
		int[] n=new int[size];
		for(int i=0;i<n.length;i++) {
			System.out.println("enter number: ");
			n[i]=sc.nextInt();	
		}
		for(int i=0;i<n.length;i++) {
			fact*=n[i];
		}
		System.out.println(fact);
	}

}
