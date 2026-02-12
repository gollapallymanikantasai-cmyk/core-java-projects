package com.loopspractice;

import java.util.Scanner;

public class Count {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int count=0;
		for(int i=n;i>0;i/=10) {
			count++;
		}
		System.out.println(count);

	}

}
