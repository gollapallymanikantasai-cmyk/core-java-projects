package com.practice;

import java.util.Scanner;

public class Ternary02 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt();
		String r=m>=90?"A+":(m>=80?"A":(m>=70?"C":"FAIL"));
		System.out.println(r);
		String res=m>90?"A":(m>=80?"B":(m>=70?"c":"fail"));
		System.out.println(res);

	}

}
