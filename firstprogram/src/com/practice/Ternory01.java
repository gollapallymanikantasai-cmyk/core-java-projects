package com.practice;

import java.util.Scanner;

public class Ternory01 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=a>b?(a-b):(b-a);
		System.out.println(c);

	}

}
