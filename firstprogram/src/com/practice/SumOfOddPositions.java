package com.practice;

import java.util.Scanner;

public class SumOfOddPositions {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int count=0;
	    int sum=0;
	    int rem=0;
	    if(n>0) {
	    	while(n>0) {
	    		rem=n%10;
	    		count++;
	    		if(count%2!=0) {
	    			sum+=rem;
	    		}
	    		n/=10;
	    	}
	    	System.out.println(sum);
	    }else {
	    	System.out.println("invalid input");
	    }		
	}
}
