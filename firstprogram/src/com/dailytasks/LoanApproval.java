package com.dailytasks;

import java.util.Scanner;

public class LoanApproval {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Loan Approval System");
		System.out.println("please enter your salary here: ");
		double sal=sc.nextDouble();
		
		if(sal>=50000) {
			System.out.println("enter your cibil score: ");
			int cibil=sc.nextInt();
			if(cibil>=850) {
				System.out.println("loan approved");
			}else if(cibil>=750) {
				System.out.println("your loan has been processed");
				
			}else {
				System.out.println(" sorry!! your cibil score doesn't meet our expectations");
			}
			
		}else if (sal<50000 && sal>=30000) {
			System.out.println("enter your cibil score: ");
			int cibil=sc.nextInt();
			if(cibil>=750) {
				System.out.println("your loan is procesing");
			}else {
				System.out.println("sorry you doesnt have enough cibil score");
			}
		}else {
			System.out.println("sorry we regret to inform you that we are not able to move forward with your loan approval");
		}

	}

}
