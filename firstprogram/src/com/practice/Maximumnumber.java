package com.practice;

import java.util.Scanner;

public class Maximumnumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int m1=sc.nextInt();
		int m2=sc.nextInt();
		int m3=sc.nextInt();
		if(m1>m2) {
			System.out.println("maximum number: "+m1);
		}
		else if(m2>m3) {
			System.out.println("maximum number: "+m2);

		}else if(m3>m1) {
			System.out.println("maxium numbers: "+m3);
		}

	}

}
