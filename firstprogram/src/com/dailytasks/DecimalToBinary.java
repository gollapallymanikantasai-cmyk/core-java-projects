package com.dailytasks;

import java.util.Scanner;

public class DecimalToBinary {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		String s="";
		
		for(int i=n;i>0;i/=2) {
			int rem=i%2;
			s=rem+s;
		}
		System.out.println(s);
		

	}

}
