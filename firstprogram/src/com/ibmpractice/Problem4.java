package com.ibmpractice;

import java.util.Scanner;

public class Problem4 {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int start=sc.nextInt();
		int end=sc.nextInt();
		for(int i=start;i<=end;i++) {
			boolean status=true;
			if(i==1|| i==0) {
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
