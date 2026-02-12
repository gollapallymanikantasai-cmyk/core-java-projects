package com.loopspractice;

import java.util.Scanner;

public class SumOfNatFromRange {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int start=sc.nextInt();
		int end=sc.nextInt();
		int sum=0;
		for(int i=start;i<=end;i++) {
		     sum+=i;
		     
		}
		System.out.println(sum);

	}

}
