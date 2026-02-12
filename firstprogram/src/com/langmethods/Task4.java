package com.langmethods;

import java.util.Scanner;

public class Task4 {
	 
	 
	 static int rent=1500;
	 static int days=1;
	 static int insurance=500;
	 static String comp="mahindra";
	 
	 String company(String s){
		 
		 return "company name: "+ comp;
		 
	 }
	 
	 int numberofdays(int days){
		 return days*rent;
	 }
	 
	 int insurance(int i) {
	    Task4 c=new Task4();
	    
		i= c.numberofdays(days)+insurance;
		return i;
		 
	 }
	 
	 

	public static void main(String[] args) {
	    Task4 c=new Task4();
	    String co=c.company(comp);
	    int da=c.numberofdays(days);
	    int in=c.insurance(da);
	    System.out.println(co);
	    System.out.println(da);
	    System.out.println("insurance amount: "+insurance);
	    System.out.println("insurance with total: "+c.insurance(da));
	    


	}

}
