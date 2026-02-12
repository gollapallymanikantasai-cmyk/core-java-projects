package com.pack2;


import java.util.Scanner;

public class ArmstrongRange {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter starting number:");
		int start=sc.nextInt();
		System.out.println("enter ending number: ");
		int end=sc.nextInt();
		for(int i=start;i<=end;i++) {
			int pow=0;
			int c=0;
			for(int k=i;k>0;k/=10) {
				c++;
			}
			for(int j=i;j>0;j/=10) {
				int rem=j%10;
			    pow+=(int)Math.pow(rem, c);
			    
			}
			if(i==pow) {
		    	System.out.println(i);
		    }
		}


	}

}
