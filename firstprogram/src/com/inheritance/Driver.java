package com.inheritance;

import java.util.Scanner;

class Payment{
	void pay(double amount) {
		
	}
}
class CreditCardPayment extends Payment{
	long accountNumber;

	public CreditCardPayment(long accountNumber) {
		this.accountNumber = accountNumber;
	}
	
	void pay(double amount) {
		System.out.println("Account Number: "+accountNumber);
		System.out.println("Balance: "+amount);
	}
	
}

class DebitCardPayment extends Payment{
	long cardNumber;

	public DebitCardPayment(long cardNumber) {
		this.cardNumber = cardNumber;
	}
	
	void pay(double amount) {
		System.out.println("Card Number: "+cardNumber);
		System.out.println("Balance: "+amount);
	}
	
}

class UpiPayment extends Payment{
	int upiPin;

	public UpiPayment(int upiPin) {
		this.upiPin = upiPin;
	}
	void pay(double amount) {
		System.out.println("UPI pin: "+upiPin);
		System.out.println("Balance: "+amount);
	}
	
}

public class Driver {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your balance amount: ");
		double amount=sc.nextDouble();
		if(amount<=0) {
			System.out.println("invalid amount!!!!!!");
		}
		else {
			System.out.println("thanks for entering your balance ");
		System.out.println("now enter 1 for credit card payment , 2 for debit card payment,3 for upi payment :");
		int n=sc.nextInt();
		switch(n) {
		case 1->{
			System.out.println("enter account number: ");
			long accountNumber=sc.nextLong();
			CreditCardPayment c=new CreditCardPayment(accountNumber);
			c.pay(amount);
		}
		case 2->{
			System.out.println("enter your card number: ");
			long cardNumber=sc.nextLong();
			DebitCardPayment d=new DebitCardPayment(cardNumber);
			d.pay(amount);
		}
		case 3->{
			System.out.println("enter your upi pin: ");
			int upi=sc.nextInt();
			UpiPayment u=new UpiPayment(upi);
			u.pay(amount);
		}
		default->System.out.println("invalid number!!!!!");
		}	
		}

	}

}
