package com.practice;

import java.util.Scanner;

public class ArmStrongg {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int start=sc.nextInt();
		int end=sc.nextInt();
		for(int i=start;i<=end;i++) {
			int count=0;
			int digit=0;
			for(int j=i;j>0;j/=10) {
				count++;
			}
			for(int k=i;k>0;k/=10) {
				int rem=k%10;
				digit+=(int)Math.pow(rem, count);	
			}
			if(i==digit) {
				System.out.println(i);
			}
		}

	}

}
