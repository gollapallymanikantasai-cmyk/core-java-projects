package com.dailytasks;

import java.util.Scanner;

public class Rhombus {
	static void FindRhombus(int num) {
		for(int i=1;i<=num;i++) {
			for(int j=num;j>i;j--) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++) {
				System.out.print("*");
			}
			for(int m=1;m<i;m++) {
				System.out.print("*");
			}
			for(int n=num;n>i;n--) {
				System.out.print(" ");
			}
			System.out.println();
		}
		for(int i=1;i<=num;i++) {
			for(int j=1;j<i;j++) {
				System.out.print(" ");
			}
			for(int k=num;k>=i;k--) {
				System.out.print("*");
			}
			for(int l=num;l>i;l--) {
				System.out.print("*");
			}
			for(int m=1;m<=i;m++) {
				System.out.print(" ");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		FindRhombus(num);
	}

}
