package com.dailytasks;

import java.util.Scanner;

public class NumberPattern {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			for(int j=n;j>=i;j--) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++) {
				System.out.print(k);
			}
			for(int l=i-1;l>0;l--) {
				System.out.print(l);
			}
			for(int m=n;m>=i;m--) {
				System.out.print(" ");
			}
			System.out.println();
		}
	}
}
