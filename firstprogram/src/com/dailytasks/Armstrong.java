package com.dailytasks;

import java.util.Scanner;

public class Armstrong {
//	Check given number is a Armstrong Number or not.

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int count=0;
		int res=0;
		for(int i=n;i>0;i/=10) {
			count+=1;
		}
		for(int j=n;j>0;j/=10) {//12,12/10=1,1/10
			int rem=j%10;//123%10=3,12%10=2,1%10
			int digit=rem;//3,2,1
			int pow=(int)Math.pow(digit, count);//3,3,  2,3, 1,3
			res+=pow;
			
		}
		if(n==res) {
			System.out.println("armstrong");
		}else {
			System.out.println("not armstrong");
		}

	}

}
