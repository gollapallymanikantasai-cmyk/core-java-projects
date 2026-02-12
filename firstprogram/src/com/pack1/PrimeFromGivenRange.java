package com.pack1;

import java.util.Scanner;

public class PrimeFromGivenRange {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the starting number: ");
		int start=sc.nextInt();
		System.out.println("enter the endig number: ");
		int end=sc.nextInt();
		boolean status=true;
		for(int i=start;i<=end;i++) {	
			if(i<=1) {
				status=false;
			}else { 
				status=true;
			for(int j=2;j<=i/2;j++) {
				if(i%j==0) {
					status=false;
				}
			}
			if(status==true) {
				System.out.println(i);
			}}
			
		}
			
		

	}

}
