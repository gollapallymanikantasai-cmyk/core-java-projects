package com.patternpractice;

import java.util.Scanner;

public class Pattern3 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		System.out.println("enter a number where do you want #: ");
		int s=sc.nextInt();
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i==s && j==s) {
					System.out.print("#");
				}else {
					System.out.print("*");
				}
				
			}
			System.out.println();
		}

	}

}
