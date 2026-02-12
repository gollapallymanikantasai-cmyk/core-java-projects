package com.pack1;

import java.util.Scanner;

public class FindingArmStrongInRange {
	static void Find(int n) {
		
		for(int i=1;i<=n;i++) {
			int count=0;
			int sum=0;
			for(int j=i;j>0;j/=10) { 
				count++;
			}
			for(int k=i;k>0;k/=10) {
				int rem=k%10;
			    sum+=(int)Math.pow(rem, count);
			}
			if(i==sum) {
				System.out.println(i);
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		Find(n);

	}

}
