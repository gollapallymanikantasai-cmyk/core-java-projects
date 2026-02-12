package com.practice;

import java.util.Scanner;

public class Primee {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int start = sc.nextInt();
		int end = sc.nextInt();
		boolean isPrime=false;
					
	
			for (int i = start; i <= end; i++) {// 3;4;5
				if(i<=1) {
					isPrime=false;
				}else {
				isPrime=true;
				for(int j=2;j<=i/2;j++) {
					if(i%j==0) {
						isPrime=false;
						}	
					}
				if(isPrime) {
					   System.out.println(i);
				    }
				}
			}
		}
	}
