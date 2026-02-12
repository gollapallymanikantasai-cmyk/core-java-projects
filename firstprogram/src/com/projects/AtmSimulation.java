package com.projects;

import java.util.Scanner;

public class AtmSimulation {
	long accountNumber;
	String accountHoldersName;
	double balance;
	int pin;
	long mobileNumber;

	AtmSimulation(String accountHoldersName, long accountNumber, double balance, int pin, long mobileNumber) {
		this.accountHoldersName = accountHoldersName;
		this.accountNumber = accountNumber;
		this.balance = balance;
		this.pin = pin;
		this.mobileNumber = mobileNumber;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		AtmSimulation a = new AtmSimulation("Manikantasai", 9845678321l, 2000000, 9885, 9885409208l);
		AtmSimulation a1 = new AtmSimulation("Ajith", 9845678322l, 200000, 1234, 9885409207l);
		AtmSimulation a2 = new AtmSimulation("Krishna", 9845678311l, 2500000, 2424, 9885409209l);
		AtmSimulation a3 = new AtmSimulation("Praveen", 9845678324l, 3000000, 5656, 123456775l);

		AtmSimulation[] atm = { a, a1, a2, a3 };

		System.out.println("Hiii  Welcome to Vcube Bank!!!!!");
		System.out.println("Please Enter Your Pin: ");
		int pin = sc.nextInt();
		boolean status = false;
		for (int i = 0; i < atm.length; i++) {
			if (atm[i].pin == pin) {
				status = true;
				System.out.println(
						"Enter 1 To check balance \nEnter 2 for withdrawl \nEnter 3 for deposit \nEnter 4 to Change Pin!!\nEnter 5 for your details: ");
				int n = sc.nextInt();
				switch (n) {
				case 1 -> {
					System.out.println("Balance: " + (atm[i].balance));
				}
				case 2 -> {
					System.out.println("enter withdrawl amount: ");
					double w = sc.nextInt();
					if (w < 0) {
						System.out.println("plzz enter positive numbers");
					}
					if (w < 100 && w >= 0) {
						System.out.println("plzz enter above 100");
					} else if (w % 100 == 0) {
						atm[i].withDrawl(w);

						System.out.println("successfully Withdrawn !!!");
						System.out.println("your current balance is: " + atm[i].balance);
						System.out.println("thanks visit again!!");

					}
				}

				case 3 -> {
					System.out.println("enter deposit amount");
					double d = sc.nextDouble();
					if (d < 0) {
						System.out.println("plzz enter positive numbers");
					}
					if (d < 100 && d > 0) {
						System.out.println("plzz enter above 100");
					} else if (d % 100 == 0) {
						atm[i].deposit(d);
						System.out.println("successfully Withdrawn !!!");
						System.out.println("your current balance is: " + atm[i].balance);
						System.out.println("thanks visit again!!");

					}

				}
				case 4 -> {
					System.out.println("enter your  actual pin: ");
					int p = sc.nextInt();
					if (p == atm[i].pin) {
						System.out.println("enter new  pin: ");
						int p1 = sc.nextInt();
						if (p1 == p) {
							System.out.println("old password should not be same try again!!!!");
						} else {
							System.out.println("Re-enter again: ");
							int p2 = sc.nextInt();
							if (p1 == p2) {
								atm[i].pin = p2;
								System.out.println("your password has been changed successfully!!!");
								System.out.println("thanks visit again!!");
							}
						}
					}
				}case 5->{
					atm[i].details();
				}
				default -> System.out.println("please enter a number which displayed on the screen!!");
				}
			}
		}
		if (!status) {
			System.out.println("plzz enter correct pin!!!");
		}

	}

	void withDrawl(double w) {
		balance = balance - w;
	}
	
	void details() {
		System.out.println("Account Number: "+accountNumber);
		System.out.println("Account Holders Name: "+accountHoldersName);
		System.out.println("Registered Mobile Number: "+mobileNumber);
		System.out.println("Account Balance: "+balance);
	}

	void deposit(double d) {
		balance = balance + d;
	}

}
