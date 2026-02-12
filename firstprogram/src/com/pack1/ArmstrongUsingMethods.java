package com.pack1;

import java.util.Scanner;

public class ArmstrongUsingMethods {
	
	static int length(int l) {
		int count=0;
		for(int i=l;i>0;i/=10) {
			count++;
		}
		return count;
	}
	
	static boolean isBoolean(int n) {
		int l=length(n);
		int temp=n;
		int sum=0;
		int rem=0;
		while(n>0) {
			rem=n%10;
			sum+=(int)Math.pow(rem, l);
			n/=10;
		}
		return temp==sum;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		if(isBoolean(n)) {
			System.out.println("armstrong");
		}else {
			System.out.println("not armstrong");
		}
	}

}
