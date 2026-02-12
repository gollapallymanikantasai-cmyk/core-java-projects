package com.allproblems;

import java.util.Scanner;

public class PerfectNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int temp=n;
		int sum=0;
		for(int i=1;i<n;i++) {
			if(n%i==0) {
				sum+=i;
			}
		}
		if(temp==sum) {
			System.out.println("perfect Number");
		}else {
			System.out.println("not perfectNumber");
		}
	}
}
