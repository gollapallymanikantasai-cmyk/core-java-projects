package com.allproblems;

import java.util.Scanner;

public class AutoMorphicNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int pow=n*n;
		int temp=n;
		boolean status=true;
		while(temp>0) {
			if(temp%10!=pow%10) {
				status=false;
				break;
			}
			temp/=10;
			pow/=10;
		}
		if(status) {
			System.out.println("Automorphic");
		}else {
			System.out.println("not an automorphic");
		}

	}

}
