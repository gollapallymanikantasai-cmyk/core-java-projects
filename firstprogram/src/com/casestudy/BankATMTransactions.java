package com.casestudy;

import java.util.Scanner;

public class BankATMTransactions {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	    int balance=5000;
	    int withdrawl_amount;
		while(true) {
			System.out.println("enter your amount: ");
			withdrawl_amount=sc.nextInt();
			if(withdrawl_amount>balance) {
				System.out.println("you have insufficient balance");
			}
			if(withdrawl_amount<100 && withdrawl_amount>0) {
				System.out.println("please enter above 100 rs");
			}
			if(withdrawl_amount%100==0) {
				balance=balance-withdrawl_amount;
				System.out.println("debited amount: "+withdrawl_amount);
				System.out.println("available balance:"+balance);

				
			}
			if(withdrawl_amount==0) {
				break;
			}
			
		}
		
		
	}

}
