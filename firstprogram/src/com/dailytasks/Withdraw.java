package com.dailytasks;

import java.util.Scanner;

public class Withdraw {

	public static void main(String[] args) {
		BankingClass b=new BankingClass();
		b.setName("manikantsai");
		b.setaccount(123456);
		b.setBalance(200000);
		String name=b.get();
		long acn=b.getaccount();
		double bal=b.getBalance();
		Scanner sc=new Scanner(System.in);
		System.out.println("click d if you want to deposit or click w for withdrawl");
		String in=sc.next();
		if(in.equals("d")) {
			System.out.println("enter deposit amount");
			double deposit=sc.nextInt();
			if(deposit<=0) {
				System.out.println("invalid");
			}else {
				System.out.println(bal+deposit);
			}
		}else if(in.equals("w")) {
			System.out.println("enter withdrawl amount");
			double withdraw=sc.nextInt();
			if(withdraw>bal || withdraw<0) {
				System.out.println("insufficient");
			}
			else {
				System.out.println(bal-withdraw);
			}
		}
	}

}
