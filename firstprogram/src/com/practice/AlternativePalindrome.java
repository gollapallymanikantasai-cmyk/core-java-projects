package com.practice;

import java.util.Scanner;

public class AlternativePalindrome {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.println("start");
		int start=sc.nextInt();
		System.out.println("end");
		int end=sc.nextInt();
		int count=0;
		int sum=0;
		for(int i=start;i<=end;i++) {
			
			int rev=0;
			for(int j=i;j>0;j/=10) {
				int rem=j%10;
				rev=rev*10+rem;
				
			}
			if(i==rev) {
				count++;
				if(count%2!=0) {
					sum+=i;
				}	
			}
			
		}
		System.out.println(sum);

	}

}
