package com.loopspractice;

import java.util.Scanner;

public class BuzzNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		String s="";
		int rev=0;
		int count=0;
		for(int  i=n;i>0;i/=10) {
			int rem=i%10;
			rev=rev*10+rem;
			count++;
		}
		for(int j=rev;j>0;j/=10) {
			int r=j%10;
			s+=r;
			count++;
		}
	   int s1=s.charAt(count-1);
	   System.out.println(s1);
	}

}
