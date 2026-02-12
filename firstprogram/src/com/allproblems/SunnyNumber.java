package com.allproblems;

import java.util.Scanner;

public class SunnyNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int n1=n+1;
		int sqrt=(int)Math.sqrt(n1);
		if(sqrt*sqrt==n1) {
			System.out.println("sunny Number");
		}else {
			System.out.println("not a sunny Number");
		}

	}

}
