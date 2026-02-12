package com.allproblems;

import java.util.Scanner;

public class NeonNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int pow=(int) Math.pow(n, 2);
		int sum=0;
		for(int i=pow;i>0;i/=10) {
			int rem=i%10;
			sum+=rem;
		}
		if(n==sum) {
			System.out.println("neon");
		}else {
			System.out.println("not neon");
		}

	}

}
