package com.pack2;

import java.util.Scanner;

public class PrimeRangeFinder {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter starting number:");
	    int start=sc.nextInt();
	    System.out.println("enter ending number");
	    int end=sc.nextInt();
	    for(int i=start;i<=end;i++) {
	    	boolean isBoolean=true;
	    	if(i<=1) {
	    		isBoolean=false;
	    	}
	    	for(int j=2;j<=i/2;j++) {
	    		if(i%j==0) {
	    			isBoolean=false;
	    		}
	    	}
	    	if(isBoolean) {
	    		System.out.println(i);
	    	}
	    }

	}

}
