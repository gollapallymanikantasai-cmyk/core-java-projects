package com.pack2;

import java.util.Scanner;

public class StrongNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		int temp=n;
		while(n>0) {
			int fact=1;
			int rem=n%10;
			n/=10;
			while(rem>1) {
				fact*=rem;
				rem-=1;
			}
			sum+=fact;
		}
		if(temp==sum) {
			System.out.println("strong");
		}else {
			System.out.println("not strong");
		}
	}
}
