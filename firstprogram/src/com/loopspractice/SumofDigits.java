package com.loopspractice;

import java.util.Scanner;

public class SumofDigits {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		for(int i=n;i>0;i/=10) {
			int rem=i%10;
			sum+=rem;
		}
		System.out.println(sum);

	}

}
