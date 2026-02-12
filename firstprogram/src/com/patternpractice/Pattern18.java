package com.patternpractice;

import java.util.Scanner;

public class Pattern18 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		for(int i=1;i<=n;i++) {
			int prev=1;
			int pres=1;
			int fut=1;
			for(int j=1;j<=i;j++) {
				System.out.print(fut+" ");
				fut=prev+pres;
				prev=pres;
				pres=fut;
			}
			System.out.println();
		}

	}

}
