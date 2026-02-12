package com.dailytasks;

import java.util.Scanner;

public class Ascii {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
//		int n=sc.nextInt();
//		char c=(char)n;
		char c=sc.next().charAt(0);
		int n=c;
		System.out.println(n);
	}

}
