package com.allproblems;

import java.util.Scanner;

public class MagicNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		while(n>9) {
			sum=0;
			while(n>0) {
				int rem=n%10;
				sum+=rem;
				n/=10;
				
			}
			n=sum;
		}
		if(n==1) {
			System.out.println("magical number");
		}else {
			System.out.println("not a magic number");
		}
	}

}
