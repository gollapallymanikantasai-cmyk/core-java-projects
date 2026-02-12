package com.loopspractice;

import java.util.Scanner;

public class SpyNumber {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		int product=1;
		for(int i=n;i>0;i/=10) {
			int rem=i%10;
			sum+=rem;
			product*=rem;
}
		if(sum==product) {
			System.out.println("spy ");
		}else {
			System.out.println("not spy");
		}

	}

}
