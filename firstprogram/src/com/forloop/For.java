package com.forloop;

import java.util.Scanner;

public class For {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int i;
		int count=0;
		if(n<=0) {
			System.out.println("plzz enter numbers from 1 to n");
		}else if(n==2) {
			System.out.println(n);
		}
		for(i=1;i<=n;i++) {
			if(n%i==0) {
				System.out.println(i);
				count++;
			}
			if(count==2) {
				System.out.println(i);
			}
		}
		

	}

}
