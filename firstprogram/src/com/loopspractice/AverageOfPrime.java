package com.loopspractice;

import java.util.Scanner;

public class AverageOfPrime {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int start=sc.nextInt();
		int end=sc.nextInt();
		int count=0;
		int sum=0;
		for(int i=start;i<=end;i++) {
			if(isPrime(i)) {
				count++;
				sum+=i;
			}
		}
		double avg=(double)sum/count;
		System.out.printf("%.2f",avg);
		}
		static boolean isPrime(int i) {
			if(i<=1) {
				return false;
			}for(int j=2;j<=i/2;j++) {
					if(i%j==0) {
						return false;
					}
				}
				return true;	
		}
	
	}


