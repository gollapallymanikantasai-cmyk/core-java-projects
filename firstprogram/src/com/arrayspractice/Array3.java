package com.arrayspractice;

import java.util.Scanner;

public class Array3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int[] arr=new int[size];
		int sum=0;
		System.out.println("enter "+size+" numbers to get sum: ");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
			sum+=arr[i];
		}
		System.out.println("sum of given numbers in the array: "+sum);

	}

}
