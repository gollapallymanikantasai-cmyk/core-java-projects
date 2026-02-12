 package com.dailytasks;

import java.util.Scanner;

public class StrongNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		int temp=n;
		int sum=0;
//		for(int i=n;i>0;i/=10) {
//			int rem=i%10;
//			int fact=1;
//			for(int j=1;j<=rem;j++) {
//				fact*=j;
//			}
//			sum+=fact;
//		}
		while(n>0) {
			int rem=n%10;
			int fact=1;
			
			while(rem>1) {
				fact*=rem;
				rem-=1;
			}
			n/=10;
			sum+=fact;
		}
		if(temp==sum) {
			System.out.println("strong number");
		}else {
			System.out.println("not strong");
		}

	}

}
