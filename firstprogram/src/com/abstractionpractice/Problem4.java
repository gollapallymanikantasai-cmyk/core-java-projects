package com.abstractionpractice;

import java.util.Scanner;

abstract class Payment{
	abstract void makePayment();
	
}

class CreditCardPayment extends Payment{
	Scanner sc=new Scanner(System.in);
	void makePayment() {
		System.out.println("enter your balnce: ");
		double balance=sc.nextDouble();
		System.out.println("enter your credit card number: ");
		int ccn=sc.nextInt();
		System.out.println("enter your amount: ");
		double amount=sc.nextDouble();
		if(amount>balance) {
			System.out.println("insufficient balance");
		}else {
			balance-=amount;
			System.out.println("debited amount:"+amount );
			System.out.println("total balnce: "+balance);
		}
		
		
	}
}

class UPIPayment extends Payment{
	Scanner sc=new Scanner(System.in);
	void makePayment() {System.out.println("enter your balnce: ");
	double balance=sc.nextDouble();
	System.out.println("enter your upi pin: ");
	int upi=sc.nextInt();
	System.out.println("enter your amount: ");
	double amount=sc.nextDouble();
	if(amount>balance) {
		System.out.println("insufficient balance");
	}else {
		balance-=amount;
		System.out.println("debited amount:"+amount );
		System.out.println("total balnce: "+balance);
	}

		
	}
}

public class Problem4 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter 1 for credit card payment or 2 for upi payment: ");
		int n=sc.nextInt();
		switch(n) {
		case 1->{
			CreditCardPayment c=new CreditCardPayment();
			c.makePayment();

		}
		case 2->{
			UPIPayment u=new UPIPayment();
			u.makePayment();
		}
		default->System.out.println("invalid");
		}
		
	}
	

}
