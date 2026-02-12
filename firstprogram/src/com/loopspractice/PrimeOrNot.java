package com.loopspractice;

import java.util.Scanner;

public class PrimeOrNot {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		boolean status =true;
		if(n<=1) {
			status=false;
		}else {
			
			for(int j=2;j<=n/2;j++) {
				if(n%j==0) {
					status=false;
				}
			}
		}
		if(status) {
			System.out.println("prime");
		}else {
			System.out.println("not prime");
		}

	}

}
