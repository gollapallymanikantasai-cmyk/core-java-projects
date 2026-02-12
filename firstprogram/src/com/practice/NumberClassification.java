package com.practice;

import java.util.Scanner;

public class NumberClassification {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter an integer: ");
		int a=sc.nextInt();
		if(a>0) {
			System.out.println("positive");
			if(a%2==0) {
				System.out.println("even");
			}else {
				System.out.println("odd");
			}
		}else if(a<0) {
			System.out.println("negative");
			if(a<-100) {
				System.out.println("yes");
			}else {
				System.out.println("no");
			}
		}else {
			System.out.println("zero");
		}

	}

}
