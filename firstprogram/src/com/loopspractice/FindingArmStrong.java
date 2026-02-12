package com.loopspractice;

import java.util.Scanner;

public class FindingArmStrong {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int count=0;
		int sum=0;
		for(int i=n;i>0;i/=10) {
			count++;
		}
		for(int j=n;j>0;j/=10) {
			int rem=j%10;
			int pow=(int)Math.pow(rem, count);
			sum+=pow;
		}
		if(sum==n) {
			System.out.println("armstrong");
		}else {
			System.out.println("not armstrong");
		}

	}

}
