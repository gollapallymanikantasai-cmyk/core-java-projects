package com.switchcase;

import java.util.Scanner;

//Write a nested switch statement to display the type of vehicle 
//based on vehicle type (Car, Bike) and fuel type (Petrol, Diesel).

public class Test01 {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter vehicle type: ");
	    String type=sc.next();
	    switch(type){
	    	case "car","Car","CAR"->{
	    		System.out.println("enter your fuel type: ");
	    		String ft=sc.next();
	    		switch(ft) {
	    		case "petrol"->System.out.println("your vehicle is car and fuel type is petrol");
	    		case "diesel"->System.out.println("your vdehicle is car and fuel type is diesel");
	    		default->System.out.println("unknown");

	    		}
	    	}
	    	case "bike","BIKE","Bike"->{
	    		System.out.println("enter your fuel type: ");
	    		String ft=sc.next();
	    		switch(ft) {
	    		case "petrol"->System.out.println("your vehicle is bike and fuel type is petrol");
	    		case "diesel"->System.out.println("your vehicle is bike and fuel type is diesel");
	    		}	
	    	}
	    	default->System.out.println("unknown");
	    }sc.close();
	}

}
