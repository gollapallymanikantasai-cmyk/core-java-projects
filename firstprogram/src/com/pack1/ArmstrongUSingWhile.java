package com.pack1;

import java.util.Scanner;

public class ArmstrongUSingWhile {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int temp=n;
		String s=String.valueOf(n);
		int l=s.length();
		int sum=0;
		while(n>0) {
			int rem=n%10;
			n/=10;
			sum+=(int)Math.pow(rem, l);
		    
		}
		if(temp==sum) {
			System.out.println("armstrong");
		}
		else {
			System.out.println("not armstrong");
		}
		

	}

}
