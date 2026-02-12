package com.dailytasks;

import java.util.Scanner;

public class ArmstrongInRange {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int count=0;
		int res=0;
		
		for(int i=1;i<=n;i++) {
			for(int k=i;k>0;k/=10) {
				count++;//0+1=1
			}
			for(int j=i;j>0;j/=10) {
				int rem=j%10;
				int digit=rem;
				int pow=(int)Math.pow(digit, count);
				res+=pow;	
				
			}
			if(n==res) {
				System.out.println();
			}
			
		}

	}

}
