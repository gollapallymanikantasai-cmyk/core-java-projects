package com.abstractionpractice;

import java.util.Scanner;

abstract class Account{
	abstract void deposit(double amount);
	abstract void withdraw(double amount);
	abstract void getBalance();
}

class SavingsAccount extends Account{
	
	double balance;
	
	SavingsAccount(double balance){
		this.balance=balance;
	}

	@Override
	void deposit(double amount) {
		balance+=amount;
	}

	@Override
	void withdraw(double amount) {
		balance-=amount;
	}

	@Override
	void getBalance() {
		System.out.println(balance);
	}
	
}

class CurrentAccount extends Account{
	
	double balance;
	
	CurrentAccount(double balance){
		this.balance=balance;
	}
	

	@Override
	void deposit(double amount) {
		balance+=amount;
	}

	@Override
	void withdraw(double amount) {
		balance-=amount;
	}

	@Override
	void getBalance() {
     System.out.println(balance);
	}
	
}

public class Problem9 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter balance");
		double bal=sc.nextInt();
		SavingsAccount s=new SavingsAccount(bal);
		s.deposit(2000);
		s.withdraw(1000);
		s.getBalance();
		CurrentAccount c=new CurrentAccount(bal);
		c.deposit(3000);
		c.withdraw(1500);
		c.getBalance();

	}

}
