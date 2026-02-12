package com.allproblems;

import java.util.Scanner;

public class SunnyNumber1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int n1=n+1;
		boolean status=false;
		for(int i=1;i<n1;i++) {
			if(i*i==n1) {
				status=true;
			}
		}
		if(status) {
			System.out.println("sunny");
		}else {
			System.out.println("not sunny");
		}

	}

}
