package com.dailytasks;

class Account{
	long accountNumber;
	String accountHolderName;
	double balance;
	
	public Account(long accountNumber, String accountHolderName, double balance) {
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
	}

	double calculateInterest() {
		return 0;
	}
	
	void displayDetails() {

		System.out.println("AccountNumber: "+accountNumber);
		System.out.println("AccountHoldersName: "+accountHolderName);
		System.out.println("balance: "+balance);
	}
}

class SavingsAccount extends Account{
	
	SavingsAccount(long accountNumber, String accountHolderName,double balance){
		super( accountNumber,  accountHolderName, balance);
	}
	double interestRate=0.05;
	 double calculateInterest(){
		balance=balance+balance*interestRate;
		return balance;
	}
	
}

class CurrentAccount extends Account{
	double interest=0.02;
	CurrentAccount(long accountNumber,String AccountHoldersname,double balance){
		super( accountNumber, AccountHoldersname, balance);
	}
	double calculateInterest(){
		balance=(balance-balance*interest)-100;
		return balance;
	}
}

public class Testdemo {

	public static void main(String[] args) {
		
		SavingsAccount s=new SavingsAccount(12345678,"manikantasai",20000);
		CurrentAccount c=new CurrentAccount(234567890,"ajith",30000);
		s.calculateInterest();
		s.displayDetails();
		c.calculateInterest();
		c.displayDetails();
		


	}

}
