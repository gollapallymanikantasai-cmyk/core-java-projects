package com.loopspractice;

import java.util.Scanner;

public class SquareOfNumber {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		if(n<0) {
			n=-n;
		}
		for(int i=1;i<=n;i++) {
			sum+=(int)Math.pow(i, 2);
		}
		System.out.println(sum);
	}

}
