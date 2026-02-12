package com.loopspractice;

import java.util.Scanner;

public class SpyNumberInRange {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int start=sc.nextInt();
		int end=sc.nextInt();
		for(int i=start;i<=end;i++) {
			int sum=0;
			int prod=1;
			for(int j=i;j>0;j/=10) {
				int rem=j%10;
				sum+=rem;
				prod*=rem;
			}
			if(sum==prod) {
				System.out.println(i);
			}
		}

	}

}
