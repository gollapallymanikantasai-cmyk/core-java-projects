package com.practice;

import java.util.Scanner;

public class EvOd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number to check its even or odd");
		int n=sc.nextInt();
		if(n>=0) {
			if(n%2==0) {
				System.out.println("even");
				
			}else {
				System.out.println("odd");
			}
			
		}else {
			System.out.println("its a negative number");
		}
		

	}

}
