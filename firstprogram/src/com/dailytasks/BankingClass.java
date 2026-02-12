package com.dailytasks;

public class BankingClass {
	
	private String holdersName;
	private long accountNumber;
	private double balance;
	
	public void setName(String holdersName) {
		this.holdersName=holdersName;
	}
	
	public String get() {
		return holdersName;
	}
	
	public void setaccount(long accountNumber) {
		if(accountNumber>0) {
			this.accountNumber=accountNumber;
		}
		
	}
	public long getaccount() {
		return accountNumber;
	}
	
	public void setBalance(double balance) {
		if(balance<=0) {
			System.out.println("invalid");
		}else {
			this.balance=balance;
		}
	}
	
	public double getBalance() {
		return balance;
	}
	
	


}
