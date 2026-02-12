package com.loopspractice;

import java.util.Scanner;

public class PrimeFromRange {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int start=sc.nextInt();
		int end=sc.nextInt();
		int count=0;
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
				System.out.println(i);
			}
			
		}

	}

}
