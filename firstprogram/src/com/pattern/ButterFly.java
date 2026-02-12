package com.pattern;

import java.util.Scanner;

public class ButterFly {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println();
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			for(int k=n;k>i;k--) {
				System.out.print(" ");
			}
			for(int m=n;m>i;m--) {
				System.out.print(" ");
			}
			for(int o=1;o<=i;o++) {
				System.out.print("*");
			}
			System.out.println();
		}
		for(int i=1;i<=n;i++) {
			for(int j=n;j>i;j--) {
				System.out.print("*");
			}
			for(int k=1;k<=i;k++) {
				System.out.print(" ");
			}
			for(int m=1;m<=i;m++) {
				System.out.print(" ");
			}
			for(int o=n;o>i;o--) {
				System.out.print("*");
			}
			System.out.println();
		}

	}

}
