package com.dailytasks;

import java.util.Scanner;

public class MaxNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int max=0;
		int rem=0;
		for(int i=n;i>=0;i/=10) {
		    rem=i%10;
			if(rem>max) {
				max=rem;
				
			}
		}
		System.out.println(max);
		
		

	}

}
