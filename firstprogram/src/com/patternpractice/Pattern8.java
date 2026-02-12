package com.patternpractice;

import java.util.Scanner;

public class Pattern8 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		for(int i=1;i<n;i++) {
			int k=n;
			int m=n;
			for(int j=1;j<=i;j++) {
				System.out.print(k);
				k-=1;
			}
			for(int l=n;l>i;l--) {
				System.out.print(k);
				
			}
			System.out.println();
		}

	}

}
