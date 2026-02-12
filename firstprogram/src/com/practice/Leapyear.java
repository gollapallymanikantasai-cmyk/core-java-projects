package com.practice;

import java.util.Scanner;

public class Leapyear {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int l=sc.nextInt();
		if(l%4==0) {
			if(l%100==0) {
				if(l%400==0) {
					System.out.println("leap year");
				}else {
					System.out.println("its not a leap year");
				}
			}else {
				System.out.println("its a leap year");
			}
			
		}else {
			System.out.println("its not a leap year");
		}

	}

}
