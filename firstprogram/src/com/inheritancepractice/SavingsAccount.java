package com.inheritancepractice;

//Class BankAccount with:
//
//void deposit(double amount)
//
//void withdraw(double amount)
//
//Subclass SavingsAccount overrides withdraw() to limit daily withdrawal.
//Also overload withdraw(double amount, String reason).

class BankAccount{
	double balance=1000;
	void deposit(double amount) {
		balance+=amount;
		System.out.println("deposited amount : "+amount);
		System.out.println("total balance: "+balance);
		
	}
	
	void withdrawl(double amount){
		System.out.println("withdrawl amount: "+amount);
		balance-=amount;
		System.out.println("total balance: "+balance);
	}
	
}

public class SavingsAccount extends BankAccount {
	
	@Override
	void withdrawl(double amount){
		if(amount<1000 && amount%100==0) {
			System.out.println("withdrawl amount: "+amount);
			balance-=amount;
			System.out.println("total balance: "+balance);
		}
	}
	
	void withdrawl(double amount,String reason) {
		balance-=amount;
		System.out.println("withdrawl amout: "+ amount);
		System.out.println("reason: "+reason);
		System.out.println(balance);
	}

	public static void main(String[] args) {
		SavingsAccount s=new SavingsAccount();
		s.withdrawl(500);
		s.deposit(1000);
		s.withdrawl(500, "hospital");

	}

}
