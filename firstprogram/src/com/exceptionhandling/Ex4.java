package com.exceptionhandling;

import java.util.Scanner;

class NegativeException extends Exception{
	NegativeException(String s){
		super(s);
	}
}

class AboveBalanceException extends Exception{
	AboveBalanceException(String s){
		super(s);
	}
}

public class Ex4 {
	int pin;
	double balance;
	double withdrawl;
	double credit;
	
	Ex4(double balance,double withdrawl,double credit,int pin){
		this.balance=balance;
		this.withdrawl=withdrawl;
		this.credit=credit;	
		this.pin=pin;
	}
	
	void withdraw() throws NegativeException,AboveBalanceException{
		if(withdrawl<0) {
			throw new NegativeException("please enter above zero");
		}if(withdrawl>balance) {
			throw new AboveBalanceException("please enter the amount less than the balance!!");
		}
		else {
			System.out.println("withdraw amount: "+withdrawl);
			System.out.println("total balance: "+(balance-withdrawl));

		}
	}
	
	void pinNumber()throws NegativeException {
		if(pin<0) {
			throw new NegativeException("please enter above zero values");
		}else {
			System.out.println("success");
		}
	}
	
	void credit() throws NegativeException{
		if(pin<0) {
			throw  new NegativeException("please enter above Zero");
			
		}else {
			System.out.println("credit amount: "+credit);
			System.out.println("Total balance: "+(balance+credit));
		}
	}
	public static void main(String[] args) throws NegativeException, AboveBalanceException {
		Scanner sc=new Scanner(System.in);
		double balance=sc.nextDouble();
		int pin=sc.nextInt();
		double withdrawl=sc.nextDouble();
		double credit=sc.nextDouble();
		Ex4 e=new Ex4(balance,withdrawl,credit,pin);
		try {
			e.pinNumber();
			e.withdraw();
			e.credit();
		}catch(Exception e1) {
			e.pinNumber();
			e.withdraw();
			e.credit();}finally {
			System.out.println("thank you!!");
		}
	}

}
