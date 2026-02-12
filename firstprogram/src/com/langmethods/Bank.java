package com.langmethods;

public class Bank {
	
	static double balance=1000;
	
	boolean withdraw(double b) {
		if(b<=balance) {
			balance=balance-b;
			System.out.println("withdraw amount: "+b);
			System.out.println("Available balance: "+ balance);
			return true;
		}
		
		else {
		   System.out.println("Insufficient Balance");
		   return false;
		}
	}

	public static void main(String[] args) {
		
		Bank ba=new Bank();
		boolean b=ba.withdraw(500);
		System.out.println("checking : "+b);
		ba.withdraw(600);
		

	}

}
