package com.allproblems;

import java.util.Scanner;

public class ArmStrongNumbersInRange {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int start=sc.nextInt();
		int end=sc.nextInt();
		for(int i=start;i<=end;i++) {
			int sum=0;
			int count=0;
			for(int k=i;k>0;k/=10) {
				count++;
			}
			for(int j=i;j>0;j/=10) {
				int rem=j%10;
				sum+=(int) Math.pow(rem, count);
			}
			if(i==sum) {
				System.out.println(i);
			}
		}

	}

}
