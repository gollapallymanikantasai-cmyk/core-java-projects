package com.casestudy;

public class BankingSystem {
	String name;
	long accountNumber;
	double balance;
	
	BankingSystem(){
		this("unknown",0,0.0);
	}
	
	BankingSystem(String name,long accountNumber,double balance){
		this.accountNumber=accountNumber;
		this.balance=balance;
		this.name=name;
	}

}

class Accountdetails extends BankingSystem{
	
	double interest;
	
	Accountdetails(String name,long accountNumber,double balance,double interest){
		super(name,accountNumber,balance);
		this.balance=balance+balance*interest;
	}
	public static void main(String[] args) {
	
		Accountdetails a1=new Accountdetails("ajith",11234555,25000,0.05);
		a1.display();
	}
	void display() {
		System.out.println("customername: "+name);
		System.out.println("accountnumber: "+accountNumber);
		System.out.println("balance: "+balance);
	}
}
