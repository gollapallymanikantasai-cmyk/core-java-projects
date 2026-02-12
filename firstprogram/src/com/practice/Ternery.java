package com.practice;

import java.util.Scanner;

public class Ternery {
    //task1
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		String r= a>0?"postive":(a<0?"negative":"Zero");
		System.out.println(r);

	}

}
