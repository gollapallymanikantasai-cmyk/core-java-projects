package com.projects;

import java.util.Scanner;

public class PersonalLoan extends Loan{
	static Scanner sc=new Scanner(System.in);	
	public static void main(String[] args) {
		PersonalLoan pl=new PersonalLoan();
		int cibil=pl.getCibil();
		double sal=pl.getSalary();
		boolean isValid=pl.isValidate();
		if(isValid) {
			if((cibil>750) && (sal>100000)) {
				System.out.println("congratulations ");
				System.out.println("interest rate: "+pl.roi());
				pl.getAddress();
				
			}else {
				System.out.println("rejected");
			}
		}
		
		

	}

}
