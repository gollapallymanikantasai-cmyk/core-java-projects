package com.loopspractice;

import java.util.Scanner;

public class StrongNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		for(int i=n;i>0;i/=10) {
			int rem=i%10;
			int fact=1;
			for(int j=rem;j>1;j--) {
				fact*=j;
			}
			sum+=fact;
		}
		if(sum==n) {
			System.out.println("strong");
		}else {
			System.out.println("not strong");
		}

	}

}
