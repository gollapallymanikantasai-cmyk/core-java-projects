package com.pack2;

import java.util.Scanner;

public class AlternativeArmstrong {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter start: ");
		int start=sc.nextInt();
		System.out.println("enter end: ");
		int end=sc.nextInt();
		int count=0;
		for(int i=start;i<=end;i++) {
			int pow=0;
			int c=0;
			count++;
			
			for(int j=i;j>0;j/=10) {
				c++;
			}
			for(int k=i;k>0;k/=10) {
				int rem=k%10;
				pow+=(int)Math.pow(rem, c);
			}
			if(i==pow) {
				if(count%2==1) {
					System.out.println(i);
				}
			}
		}

	}

}
