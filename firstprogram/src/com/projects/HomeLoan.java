package com.projects;

import java.util.Scanner;

public class HomeLoan extends Loan {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		HomeLoan h=new HomeLoan();
		double salary=h.getSalary();
		int cibil=h.getCibil();
		boolean isValid=h.isValidate();
		if(isValid) {
			if(salary>600000 && cibil>700) {
				System.out.println("congratulations");
				System.out.println("your ROI is: "+h.roi());
				h.getAddress();
			}
		}

	}

}
