package com.practice;

import java.util.Scanner;

public class PoNeZo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your number");
		int n=sc.nextInt();
		if(n<0) {
			System.out.println("negative");
		}else if(n>0) {
			System.out.println("postive");
		}
		else {
			System.out.println("zero");
		}

	}

}
