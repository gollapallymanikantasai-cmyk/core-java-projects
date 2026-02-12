package com.pack2;

import java.util.Scanner;

public class ArmStrongInARange {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter start:");
		int start=sc.nextInt();
		System.out.println("enter end:");
		int end=sc.nextInt();
		for(int i=start;i<=end;i++) {
			int sum=0;
			int count=0;
			int pow=0;
			for(int k=i;k>0;k/=10) {
				count++;
			}
			for(int j=i;j>0;j/=10) {
				int rem=j%10;
				 pow+=(int)Math.pow(rem, count);
//				sum+=pow;
			}
			if(i==pow) {
				System.out.println(i);
			}
		}

		

	}

}
