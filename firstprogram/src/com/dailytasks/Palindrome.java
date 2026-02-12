package com.dailytasks;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int rev=0;
//	    for(int i=n;i>0;i=i/10) {
//	    	int rem=i%10;//1,2
//	    	rev=rev*10+rem;//1,12 
//		}
		int org=n;
		while(n>0) {
			int rem=n%10;
			rev=rev*10+rem;
			n/=10;
		}
	    if(org==rev) {
	    	System.out.println("palindrome");
	    }else {
	    	System.out.println("not palindrome");
	    }
	

	}

}
