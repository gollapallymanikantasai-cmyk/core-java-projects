package com.pattern;

import java.util.Scanner;

public class Rhombus {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			for(int j=n;j>i;j--) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++) {
				System.out.print(" *");
			}
			System.out.println();
		}
		for(int m=1;m<=n;m++) {
			for(int s=1;s<=m;s++) {
				System.out.print(" ");
			}
			for(int a=n;a>m;a--) {
				System.out.print(" *");
			}
			System.out.println();
		}


	}

}
