package com.loopspractice;

import java.util.Scanner;

public class Highestspan {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int min=9;
		int max=0;
		for(int i=n;i>0;i/=10) {
			int rem=i%10;
			if(rem<min) {
				min=rem;
			}
			if(rem>max) {
				max=rem;
			}
		}
		int span=max-min;
		System.out.println(span);

	}

}
