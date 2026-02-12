package com.allproblems;

import java.util.Scanner;

public class ArmStrongNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int count=0;
		int sum=0;
		for(int i=n;i>0;i/=10) {
			count++;
		}
		for(int i=n;i>0;i/=10) {
			int rem=i%10;
			sum+=(int)Math.pow(rem, count);
		}
		if(n==sum) {
			System.out.println("Armstrong");
		}else {
			System.out.println("NOt an Armstrong");
		}

	}

}
