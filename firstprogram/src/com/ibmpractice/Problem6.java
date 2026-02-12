package com.ibmpractice;

import java.util.Scanner;

public class Problem6 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int count=0;
		int pow=0;
		for(int i=n;i>0;i/=10) {
			count++;
		}
		for(int i=n;i>0;i/=10) {
			int rem=i%10;
			 pow+=(int)Math.pow(rem, count);
		}
		if(pow==n) {
			System.out.println("armstrong number");
		}else {
			System.out.println("not armstrong");
		}
	}

}
