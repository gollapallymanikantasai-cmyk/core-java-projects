package com.dailytasks;

import java.util.Scanner;

public class Calculator {
	
	static Scanner sc=new Scanner(System.in);
	static String consumerName=sc.next();
	static double units=sc.nextDouble();
	static String companyName=sc.next();
	static double totalUnits;
	static double revenue;
	final static double finalCost=7.5;
	
	 void setData(String consumerNamee,double unitss,String companyNamee){
		
		consumerName=consumerNamee;
		units=unitss;
	    Calculator.companyName=companyNamee;
		generateBill();
	}
	
	void generateBill() {
		totalUnits+=units;
		double amount=totalUnits*finalCost;
		double tax=amount*0.05;
		double billAmount=amount+tax;
		revenue+=billAmount;
		System.out.println("revenue: "+revenue);
	}
	
	public static void main(String[] args) {
		Calculator c=new Calculator();
		
	 c.setData(consumerName,units,companyName);
	 c.display();
		
		

	}
	
	void display() {
		System.out.println("consumerName: "+consumerName);
		System.out.println("units: "+units);
		System.out.println("companyName: "+companyName);
		System.out.println("totalUnits: "+totalUnits);
		
	}
	
	

}
