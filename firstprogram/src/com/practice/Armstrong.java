package com.practice;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int count=0;
		int res=0;
		for(int i=n;i>0;i/=10) {
			count++;
		}
		for(int j=n;j>0;j/=10) {//153/10=15,15/10=1,
			int rem=j%10;//153%10=3,15%10=5,1%10=1
			int pow=(int) Math.pow(rem, count);//3,3, 5,3,  1,3
			res+=pow;//0+27=27,27+125,152+1=153
		}
		if(n==res) {
			System.out.println("armstrong");
		}else {
			System.out.println("not armstrong");
		}

	}

}
