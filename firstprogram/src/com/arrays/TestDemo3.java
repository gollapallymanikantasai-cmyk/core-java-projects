package com.arrays;

import java.util.Scanner;

public class TestDemo3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your size: ");
		int size=sc.nextInt();
		int sum=0;
		int avg=0;
		int[] n=new int[size];
		for(int i=0;i<n.length;i++) {
			System.out.println("enter a number: ");
			n[i]=sc.nextInt();
		}
		for(int i=0;i<n.length;i++) {
			sum+=n[i];
		}
		avg=sum/n.length;
		System.out.println(sum);
		System.out.println(avg);
	}
}
