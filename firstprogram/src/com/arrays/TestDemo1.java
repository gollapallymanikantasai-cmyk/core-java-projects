package com.arrays;

import java.util.Scanner;

public class TestDemo1 {
	
	static int[] number;

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your array size: ");
		int size=sc.nextInt();
		number=new int[size];
		
		for(int i=0;i<number.length;i++) {
		    System.out.println("enter a number: ");
			number[i]=sc.nextInt();
		}
		
		for(int i=0;i<number.length;i++) {
			System.out.print(number[i]+" ");
		}
		

	}

}
