package com.allproblems;

import java.util.Scanner;

public class StrongNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int s=0;
		for(int i=n;i>0;i/=10) {
			int rem=i%10;
			int fact=1;
			while(rem>0) {
				fact*=rem;
				rem--;
			}
			s+=fact;
		}
		if(s==n) {
			System.out.println("strong number!");
		}else {
			System.out.println("not a strong number");
		}

	}

}
