package com.practice;

import java.util.Scanner;

public class AlternativePrimeNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("start");
		int start=sc.nextInt();
		System.out.println("end");
		int end=sc.nextInt();
		int count=0;
		double avg=0;
		int sum=0;
		for(int i=start;i<=end;i++) {
			boolean status=true;
			if(i<=1) {
				status=false;
			}
			for(int j=2;j<=i/2;j++) {
				if(i%j==0) {
					status=false;
				}
			}
			if(status) {
				count++;
				if(count%2!=0) {
					sum+=i;
				}
			}
			
		}
		avg=(double)sum/count;
		System.out.println(avg+" "+count);

	}

}
