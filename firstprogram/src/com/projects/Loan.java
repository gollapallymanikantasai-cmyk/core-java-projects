package com.projects;

import java.util.Scanner;

public class Loan {

	static Scanner sc = new Scanner(System.in);
	
	double roi() {
		double roi=9.5;
		return roi;
	}
 
	int getCibil() {
		System.out.println("enter your cibil score:");
		int cibil = sc.nextInt();
		return cibil;
	}

	double getSalary() {
		System.out.println("enter your salary: ");
		double salary = sc.nextDouble();
		return salary;
	}

	boolean isValidate() {
		System.out.println("enter your aadhar number: ");
		String aadhar = sc.next();
		if(!aadhar.matches("\\d{12}")) {
			System.out.println("plzz enter 12 digits number");
			return false;
		}
		System.out.println("enter your pan number: ");
		String pan=sc.next();
		if(!pan.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}")) {
			System.out.println("plzz enter according to this format ABCDE1234E");
			return false;
		}
		System.out.println("details are valid");
		return true;
	}
	
	void getAddress() {
		System.out.println("enter your flatNo: ");
		String flat=sc.next();
		System.out.println("enter your city: ");
		String city=sc.next();
		System.out.println("enter your pincode: ");
		int pincode=sc.nextInt();
		System.out.println("flat: "+flat+" city: "+city+" pincode: "+pincode);
	}

}
