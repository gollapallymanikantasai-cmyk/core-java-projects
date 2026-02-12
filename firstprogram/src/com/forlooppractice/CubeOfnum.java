package com.forlooppractice;

import java.util.Scanner;

public class CubeOfnum {
//	Print cubes of numbers from 1 to 10
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			System.out.println(i*i*i);
		}

	}

}
