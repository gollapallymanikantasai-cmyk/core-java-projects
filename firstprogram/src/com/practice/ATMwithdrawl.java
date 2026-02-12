package com.practice;

import java.util.Scanner;

public class ATMwithdrawl {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("enter account balance: ");
        double ab=sc.nextDouble();
        System.out.println("enter withdrawl amount: ");
        double wa=sc.nextDouble();
        if(wa>ab) {
        	System.out.println("insufficient funds");
        }else {
        	if(wa%100==0) {
        		System.out.println("transaction successful");
        	}else {
        		System.out.println("enter amount in multiples of 100");
        	}
        }
	}

}
