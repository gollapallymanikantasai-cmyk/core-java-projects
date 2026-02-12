package com.loopspractice;

import java.util.Scanner;

public class PrintArmstrongInRange {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("start");
		int start=sc.nextInt();
		System.out.println("end");
		int end=sc.nextInt();
		for(int i=start;i<=end;i++) {
			int count=0;
			int sum=0;
			for(int j=i;j>0;j/=10) {
				count++;
			}
			for(int k=i;k>0;k/=10) {
				int rem=k%10;
				sum+=(int)Math.pow(rem, count);
			}
			if(i==sum) {
				System.out.println(i);
			}
		}

	}

}
